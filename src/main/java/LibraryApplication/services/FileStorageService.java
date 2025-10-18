package LibraryApplication.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {
    @Value("${upload.path}")
    private String uploadPath;

    public String store(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }

        String filename = generateFilename(file.getOriginalFilename());
        Path filePath = prepareUploadDir().resolve(filename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + filename;
    }

    public void delete(String filePath) throws IOException {
        if (filePath != null && !filePath.isEmpty()) {
            String filename = extractFilename(filePath);
            Path path = Paths.get(uploadPath, filename);
            Files.deleteIfExists(path);
        }
    }

    private Path prepareUploadDir() throws IOException {
        Path uploadDir = Paths.get(uploadPath);
        if (!Files.exists(uploadDir)) {
            return Files.createDirectories(uploadDir);
        }
        return uploadDir;
    }

    private String generateFilename(String originalFilename) {
        return UUID.randomUUID() + "_" + originalFilename;
    }

    private String extractFilename(String filePath) {
        return filePath.substring(filePath.lastIndexOf("/") + 1);
    }
}