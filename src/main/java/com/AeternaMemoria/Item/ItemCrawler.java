package com.AeternaMemoria.Item;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Component;

@Component
public class ItemCrawler {
    private final String folderPath = "src/main/resources/files";

    public List<File> listAllFiles() throws IOException {
    try (Stream<Path> paths = Files.walk(Paths.get(folderPath),1)) {
        return paths
                .map(Path::toFile)
                .collect(Collectors.toList());
    }
}

}
