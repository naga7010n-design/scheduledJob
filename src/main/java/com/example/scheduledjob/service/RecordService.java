package com.example.scheduledjob.service;

import com.example.scheduledjob.entity.PostRecord;
import com.example.scheduledjob.repository.RecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

@Service
public class RecordService {

    private final RecordRepository repository;
    private final RestTemplate restTemplate;
    private int currentOffset = 0;

    public RecordService(RecordRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    public void fetch() {
        String url = "https://jsonplaceholder.typicode.com/posts";
        try {
            PostRecord[] response = restTemplate.getForObject(url, PostRecord[].class);
            if (response != null && response.length > 0) {
                List<PostRecord> Batch = Arrays.stream(response)
                        .skip(currentOffset)
                        .limit(5)
                        .toList();

                if (!Batch.isEmpty()) {
                    repository.saveAll(Batch);
                    currentOffset += 5;
                    System.out.println("5 NEW rows into MySQL!");
                } else {
                    currentOffset = 0;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}