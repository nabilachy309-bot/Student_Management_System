import java.io.*;
import java.util.*;

/** Stores each entity collection in its own serialized file under the data folder. */
public final class FileStore {
    private static final File DIR = new File("data");
    private FileStore() { }
    @SuppressWarnings("unchecked") public static <T> List<T> load(String file) {
        File f=new File(DIR,file); if(!f.exists()) return new ArrayList<>();
        try(ObjectInputStream in=new ObjectInputStream(new FileInputStream(f))){return (List<T>)in.readObject();}
        catch(Exception ex){throw new IllegalStateException("Cannot read "+f.getPath()+": "+ex.getMessage(),ex);}
    }
    public static <T> void save(String file,List<T> values) {
        if(!DIR.exists()&&!DIR.mkdirs()) throw new IllegalStateException("Cannot create data folder");
        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(new File(DIR,file))))
        {out.writeObject(values);}
        catch(IOException ex){throw new IllegalStateException("Cannot save "+file+": "+ex.getMessage(),ex);}
    }
}
