package utils.WriteToFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.Random;

public class writeToFile {

    public static void WriteToFileInTargetPath(String str) throws IOException {
        Random random = new Random();
        int randomInteger = (random.nextInt(900000000));
        Path targetDir = Paths.get(System.getProperty("user.dir"),"target");
        Path path = targetDir.resolve("random"+ randomInteger + ".json");
        byte[] bs = str.getBytes();
        Files.write(path, bs);
    }
}
