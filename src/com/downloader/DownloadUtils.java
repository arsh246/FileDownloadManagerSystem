package com.downloader;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DownloadUtils {

    public static boolean isValidURL(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("HEAD");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int responseCode = connection.getResponseCode();
            return (responseCode == HttpURLConnection.HTTP_OK);

        }catch (MalformedURLException e){
            System.err.println("Invalid URL " + urlString);
            return false;
        }
        catch (IOException e) {
            System.err.println("Error checking URL " + e.getMessage());
            return false;
        }

    }


    public static void downloadFile(String urlString, String destination) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        try(InputStream inputStream = connection.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(destination)){

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                fileOutputStream.write(buffer, 0, bytesRead);
            }

        }
        System.out.println("Download completed for " + url + " to " + destination);
    }


    public static boolean verifyDirectory(String directoryPath) {
        Path path = Paths.get(directoryPath);
        if (!Files.exists(path)) {
            try{
                Files.createDirectories(path);
                System.out.println(directoryPath + " is created");
                return true;
            }catch (IOException e){
                System.err.println("Failed to create the directory "+e.getMessage());
                return false;
            }
        }
        return true;
    }


}
