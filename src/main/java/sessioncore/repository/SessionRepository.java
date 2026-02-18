package sessioncore.repository;

import sessioncore.model.Session;
import sessioncore.storage.DataPaths;
import sessioncore.storage.FileIO;
import sessioncore.time.IsoWeek;

import javax.xml.crypto.Data;
import java.nio.file.Path;
import java.util.List;

public class SessionRepository {

    private DataPaths paths;

    public SessionRepository(Path root){
        this.paths = new DataPaths(root);
    }

    //List<Session> loadWeek(IsoWeek week_){ }
    void saveWeek(IsoWeek week_, List<Session> list_){
    }

    //private Session stringToSession(String in ){ }

}
