package com.springboot.controller;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.spring.model.StudentBean;
import com.springboot.repository.FileUploadRepository;

@Controller
public class FileUploadController {
@Value("${file.upload-dir}")
String uploadDir;

@Autowired
FileUploadRepository fRepo;

// 5. size limit 2MB
private static final long MAX_SIZE = 2 * 1024 * 1024;

// 6. allowed extensions
private static final List<String> ALLOWED_EXTENSIONS =
        Arrays.asList("jpg", "jpeg", "png", "gif", "webp");

// 6. allowed MIME types
private static final List<String> ALLOWED_TYPES =
        Arrays.asList("image/jpeg", "image/png", "image/gif", "image/webp");

// validation method
private String validateFile(MultipartFile file) {

    // 5. size စစ်
    if (file.getSize() > MAX_SIZE) {
        return "Photo size must be less than 2MB!";
    }

    // 6. extension 
    String fileName = file.getOriginalFilename();
    if (fileName == null || !fileName.contains(".")) {
        return "Invalid file name!";
    }

    String extension =
            fileName.substring(fileName.lastIndexOf(".") + 1)
                    .toLowerCase();

    if (!ALLOWED_EXTENSIONS.contains(extension)) {
        return "Only image files (jpg, jpeg, png, gif, webp) are allowed!";
    }

    // 6. MIME type 
    String mimeType = file.getContentType();

    if (!ALLOWED_TYPES.contains(mimeType)) {
        return "Invalid file! Real image files only allowed!";
    }

    // Real image validation
    try {
        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            return "Invalid file! Real image files only allowed!";
        }

    } catch (Exception e) {
        return "Invalid file! Real image files only allowed!";
    }

    return null;
}

// INSERT - form page
@GetMapping("/uploadForm")
public String uploadPage() {
    return "file-upload";
}

// INSERT - submit
@PostMapping("/upload")
public String uploadFile(
        @RequestParam("name") String name,
        @RequestParam("email") String email,
        @RequestParam("file") MultipartFile file,
        Model m) {
	try {

	    if(name.isBlank() || email.isBlank() || file.isEmpty()) {
	        m.addAttribute("error", "All fields are required!");
	        return "file-upload";
	    }

	    String error = validateFile(file);

	    if(error != null) {
	        m.addAttribute("error", error);
	        return "file-upload";
	    }

	    String fileName = file.getOriginalFilename();

	    File dest = new File(uploadDir + fileName);
	  //  dest.getParentFile().mkdirs();
	    file.transferTo(dest);

	    StudentBean user = new StudentBean();
	    user.setName(name);
	    user.setEmail(email);
	    user.setImagePath(fileName);

	    fRepo.upload(user);

	    m.addAttribute("filename", fileName);

	    return "success";

	} catch (Exception e) {

	    m.addAttribute("error", e.getMessage());
	    return "error";
	}
	}

// SELECT ALL
@GetMapping("/students")
public String listStudents(Model m) {

    m.addAttribute("students", fRepo.findAll());

    return "student-list";
}

// EDIT - form page
@GetMapping("/edit/{id}")
public String editForm(@PathVariable int id, Model m) {

    m.addAttribute("student", fRepo.findById(id));

    return "edit-form";
}

// EDIT - submit
@PostMapping("/update")
public String updateStudent(
        @RequestParam("id") int id,
        @RequestParam("name") String name,
        @RequestParam("email") String email,
        @RequestParam("file") MultipartFile file,
        Model m) {

    try {

        StudentBean existing = fRepo.findById(id);

        String fileName = existing.getImagePath();

        if (!file.isEmpty()) {

            String error = validateFile(file);

            if (error != null) {
                m.addAttribute("error", error);
                m.addAttribute("student", existing);
                return "edit-form";
            }

            // old photo delete
            File oldFile = new File(uploadDir + fileName);

            if (oldFile.exists()) {
                oldFile.delete();
            }

            // new photo save
            fileName =file.getOriginalFilename();

            File dest = new File(uploadDir + fileName);

            dest.getParentFile().mkdirs();

            file.transferTo(dest);
        }

        StudentBean updated = new StudentBean();

        updated.setId(id);
        updated.setName(name);
        updated.setEmail(email);
        updated.setImagePath(fileName);

        fRepo.update(updated);

        return "redirect:/students";

    } catch (Exception e) {

        m.addAttribute("error", e.getMessage());

        return "error";
    }
}


}
