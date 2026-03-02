package com.example.baitap.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.baitap.Model.Product;

@Service
public class ProductService {

    List<Product> listProduct = new ArrayList<>();

    public List<Product> getAll() {
        return listProduct;
    }

    public Product get(int id) {
        return listProduct.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public void add(Product newProduct) {
        int maxId = listProduct.stream().mapToInt(Product::getId).max().orElse(0);
        newProduct.setId(maxId + 1);
        listProduct.add(newProduct);
    }

    public void update(Product editProduct) {
        Product found = get(editProduct.getId());
        if (found != null) {
            if (editProduct.getPrice() != null) {
                found.setPrice(editProduct.getPrice());
            }
            if (editProduct.getName() != null) {
                found.setName(editProduct.getName());
            }
            if (editProduct.getImage() != null) {
                found.setImage(editProduct.getImage());
            }
        }
    }

    public void updateImage(Product newProduct, MultipartFile imageProduct) {
        String contentType = imageProduct.getContentType();
        if (contentType == null || !contentType.startsWith("image"))
            throw new IllegalArgumentException("Tệp tải lên không phải là hình ảnh!");

        if (!imageProduct.isEmpty()) {
            try {
                Path dirImages = Paths.get("static/images");
                if (!Files.exists(dirImages)) {
                    Files.createDirectories(dirImages);
                }

                String original = imageProduct.getOriginalFilename();
                if (original == null) {
                    original = "image";
                }

                // preserve extension
                String ext = "";
                String base = original;
                int dot = original.lastIndexOf('.');
                if (dot != -1) {
                    base = original.substring(0, dot);
                    ext = original.substring(dot);
                }

                String prefix = UUID.randomUUID().toString() + "-";
                int maxTotal = 200;
                int allowedBase = maxTotal - prefix.length() - ext.length();
                if (allowedBase < 0) {
                    allowedBase = 0;
                }
                if (base.length() > allowedBase) {
                    base = base.substring(0, allowedBase);
                }

                String newFileName = prefix + base + ext;

                Path pathFileUpload = dirImages.resolve(newFileName);
                Files.copy(imageProduct.getInputStream(), pathFileUpload, StandardCopyOption.REPLACE_EXISTING);
                newProduct.setImage(newFileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
