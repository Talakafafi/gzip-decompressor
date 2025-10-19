package com.example.gzip;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/decompressor")
public class DecompressController {

    @PostMapping
    public String decompressBody(@RequestBody String body) {
        return GzipUtils.decompress(body);
    }

    @GetMapping("/test")
    public String test() {
        return "App is running ✅";
    }
}
