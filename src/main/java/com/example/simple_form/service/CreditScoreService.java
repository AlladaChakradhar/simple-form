package com.example.simple_form.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CreditScoreService {


    @Autowired
    private RestTemplate restTemplate;

    @Value("${external.api.url}")
    private String apiUrl;

    public CreditScoreService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public int getCreditScore(String nationalId){
        String url=apiUrl+"/"+nationalId;
        Map<String,Object> response = restTemplate.getForObject(url, Map.class);
        int i = Integer.parseInt(nationalId);
        return response!=null && response.get("id")!=null? (int) response.get("id")*i:0;
    }
}
