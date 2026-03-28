package com.snhu.sslserver;


import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

}

@RestController
class ServerController {

    private String bytesToHex(byte[] bytes) {
        StringBuilder stringBuilder = new StringBuilder();
        for (byte b : bytes)
            stringBuilder.append(String.format("%02x", b));
        return stringBuilder.toString();

    }

    @RequestMapping("/hash")
    public String myHash() {
        String data = "Alan Abraham Puthenparambil Kochumon";
        String cipher = "SHA-256";
        StringBuilder dataBuilder = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(cipher);
            messageDigest.update(data.getBytes());
            byte[] hashByteArray = messageDigest.digest();
            dataBuilder.append("<p>data: ");
            dataBuilder.append(data);
            dataBuilder.append("</p>\n<p>Name of cipher used: ");
            dataBuilder.append(cipher);
            dataBuilder.append(". Checksum: ");
            dataBuilder.append(bytesToHex(hashByteArray));
            dataBuilder.append("</p>");
        } catch (NoSuchAlgorithmException e) {
            dataBuilder.append("<p>data: ");
            dataBuilder.append(data);
            dataBuilder.append("</p>\n<p>Exception occured: ");
            dataBuilder.append(e.getMessage());
            dataBuilder.append("</p>");
        } catch(Exception e) {
            dataBuilder.append("<p>data: ");
            dataBuilder.append(data);
            dataBuilder.append("</p>\n<p>Unknown error occured!</p>");
        }

        return dataBuilder.toString();
    }
}