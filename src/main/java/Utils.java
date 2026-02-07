import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Utils {
    private Utils(){}

    public static final int TARGET_FPS = 60;
    public static final String src = System.getProperty("user.dir"); // pasta da aplicação

    public static String readFile(String path){
        StringBuilder b = new StringBuilder();
        try {
            BufferedReader r = new BufferedReader(new FileReader(path));
            while(r.ready()){
                b.append(r.readLine()).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return b.toString();
    }
}
