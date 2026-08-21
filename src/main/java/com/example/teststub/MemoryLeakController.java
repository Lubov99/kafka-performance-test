package com.example.teststub;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MemoryLeakController {

    private static final List<byte[]> memory = new ArrayList<>();

    @GetMapping("/test/oom")
    public String createLeak() {

        while (true) {
            memory.add(new byte[1024 * 1024]);
        }
    }
}