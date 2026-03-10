package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.xml.ws.soap.MTOM;
import java.awt.Image;

@MTOM // Enables binary optimization
@WebService
public interface ImageService {
    @WebMethod
    void uploadImage(Image data, String name);
}