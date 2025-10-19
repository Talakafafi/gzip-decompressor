package com.example.gzip;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;

public class GzipUtils {

    public static String decompress(final String compressedData) {
        if (compressedData == null || compressedData.isEmpty()) {
            return compressedData;
        }

        byte[] decodedBytes = Base64.getDecoder().decode(compressedData);

        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(decodedBytes);
             GZIPInputStream gzipStream = new GZIPInputStream(byteStream);
             InputStreamReader reader = new InputStreamReader(gzipStream, StandardCharsets.UTF_8);
             BufferedReader buffered = new BufferedReader(reader)) {

            StringBuilder out = new StringBuilder();
            String line;
            while ((line = buffered.readLine()) != null) {
                out.append(line);
            }
            return out.toString();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to decompress data", e);
        }
    }
}
