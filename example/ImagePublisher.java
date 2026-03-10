package org.example;

import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

public class ImagePublisher {
    public static void main(String[] args) {
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(ImageServiceImpl.class);
        factory.setAddress("http://localhost:8081/imageservice");
        factory.create();
        System.out.println("MTOM Server is running at http://localhost:8081/imageservice");
    }
}