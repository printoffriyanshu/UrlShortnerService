package com.app.UrlShortnerService.util;

import org.springframework.stereotype.Component;

@Component
public class Base62Encoder {
    private final String base62="qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM1234567890";

    public String encodeBase62(Long id){
        StringBuilder shortCode= new StringBuilder();
        if(id==0){
            shortCode.append(base62.charAt(0));
        }
        while(id>0){
            int rem= Math.toIntExact(id % 62);
            shortCode.append(base62.charAt(rem));
            id=id/62;
        }

        return shortCode.reverse().toString();
    }

}
