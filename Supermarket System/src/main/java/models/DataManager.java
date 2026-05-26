package models;


import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.*;

public class DataManager {
    // Stores the filename/path used for saving and loading the system
    private String filename;
    // Constructor: each DataManager instance works with a specific file
    public DataManager(String filename) {
        this.filename = filename;
    }

    /**
     * Saves the entire SuperMarketSystem object to the file using
     * XStream's Object Stream Mode.
     *
     * Object Stream Mode writes objects using an XML-based object stream,
     * and it does NOT require no-argument constructors because it restores
     * objects without calling constructors.
     */
    public void save(SuperMarketSystem system) throws Exception {
        // Create XStream instance with a DOM-based XML driver
        XStream xstream = new XStream(new DomDriver());
        // Create an object output stream wrapped inside a FileWriter.
        // This writes object data into XML, one object at a time.
        ObjectOutputStream out = xstream.createObjectOutputStream(new FileWriter(filename));
        // Write the entire SuperMarketSystem object to the file
        out.writeObject(system);
        // Always close the stream to finish writing and avoid corruption
        out.close();
    }
    /**
     * Loads the SuperMarketSystem object from the file.
     * Uses XStream with security settings enabled.
     *
     * Only classes explicitly allowed can be deserialized – this prevents
     * unsafe XML from creating unexpected or malicious objects.
     */
    public SuperMarketSystem load() throws Exception {
        XStream x = new XStream(new DomDriver());
        XStream.setupDefaultSecurity(x);
        x.allowTypesByWildcard(new String[] { "models.*" });

        ObjectInputStream in = x.createObjectInputStream(new FileReader(filename));
        SuperMarketSystem system = (SuperMarketSystem) in.readObject();
        in.close();
        return system;
    }

}

