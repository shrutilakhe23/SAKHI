package com.sakhi.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.sakhi.service.FileStorageService;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${sakhi.upload.dir}")
    private String uploadDirectory;

    private static final Set<String> ALLOWED_EXTENSIONS =
            Set.of("pdf", "jpg", "jpeg", "png");

    public String storeFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a file.");
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException("File must be under 5 MB.");
        }

        String originalName =
                StringUtils.cleanPath(file.getOriginalFilename());

        String extension = "";

        int dotIndex = originalName.lastIndexOf(".");

        if (dotIndex >= 0) {
            extension = originalName.substring(dotIndex + 1)
                    .toLowerCase();
        }

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException(
                    "Only PDF, JPG, JPEG and PNG files are allowed.");
        }

        Path uploadPath = Paths.get(uploadDirectory)
                .toAbsolutePath().normalize();

        Files.createDirectories(uploadPath);

        String storedFileName =
                UUID.randomUUID() + "." + extension;

        Path targetPath = uploadPath.resolve(storedFileName);

        Files.copy(file.getInputStream(), targetPath,
                StandardCopyOption.REPLACE_EXISTING);

        return targetPath.toString();
    }
}