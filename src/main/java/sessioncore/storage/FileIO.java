package sessioncore.storage;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.nio.file.Path;

public class FileIO {

    public FileIO(){
    }

    public String read( Path path_) throws IOException {
        String data = Files.readString(path_, StandardCharsets.UTF_8);
        return  data;
    }

    public void write(Path path_, String data_ ) throws IOException {
        Files.writeString(path_, data_, StandardCharsets.UTF_8);
    }

}
