package com.wise.burnfolder.service;


import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

//Responsible to convert an S3 object key into a publicly accessible media URL.

@Service
public class MediaService {


    private final String baseUrl;

    public MediaService(@Value("${burnfolder.media.base-url}") String baseUrl){
        this.baseUrl = baseUrl;
    }

    //"songs/0001/boy-pablo_everytime.mp3" ---> "https://your-distribution.cloudfront.net/songs/0001/boy-pablo_everytime.mp3"
    public String generateMediaUrl(String objectKey){

        if (objectKey == null || objectKey.isBlank() || baseUrl == null) {
            return null;
        }

        String url = baseUrl;
        
        if(url.endsWith("/")){
            url = url.substring(0, url.length() - 1);
        }
        if(objectKey.startsWith("/")){
            objectKey = objectKey.substring(1);
        }
    
        //encodes special characters in the path.
        objectKey = UriUtils.encodePath(objectKey, StandardCharsets.UTF_8);

        return url + "/" + objectKey;


    }
    
}
