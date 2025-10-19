package com.example.gzip;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DecompressController {

    @PostMapping("/decompress")
    public String decompressBody(@RequestBody String body) {
        return GzipUtils.decompress(body);
    }
}
