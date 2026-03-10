package org.example;

import jakarta.jws.WebService;
import javax.imageio.ImageIO;
import java.awt.Image;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;

@WebService(endpointInterface = "org.example.ImageService")
public class ImageServiceImpl implements ImageService {
    @Override
    public void uploadImage(Image data, String name) {
        try {
            // Define where to save the file on your Arch system
            File outputFile = new File(name);

            // Write the binary data to the disk
            ImageIO.write((RenderedImage) data, "png", outputFile);

            System.out.println("MTOM Success: Image saved to " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error saving image: " + e.getMessage());
        }
    }
}