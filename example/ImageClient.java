package org.example;

import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import javax.imageio.ImageIO;
import java.awt.Image;
import java.net.URL;

public class ImageClient {
    public static void main(String[] args) {
        try {
            JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
            factory.setServiceClass(ImageService.class);
            factory.setAddress("http://localhost:8081/imageservice");

            ImageService client = (ImageService) factory.create();

            // Load a sample image from the web for testing
            URL url = new URL("https://www.google.com/images/branding/googlelogo/1x/googlelogo_color_272x92dp.png");
            Image img = ImageIO.read(url);

            System.out.println("Uploading image via MTOM...");
            client.uploadImage(img, "test_logo.png");
            System.out.println("Upload complete!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}