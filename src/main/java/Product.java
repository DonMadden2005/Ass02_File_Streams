import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;

public class Product implements Serializable {

    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;

    private String name;
    private String description;
    private String id;
    private double cost;

    public static final int RECORD_SIZE = (NAME_LEN + DESC_LEN + ID_LEN) * 2 + 8;

    public Product(String name, String description, String id, double cost) {
        this.name = fixLength(name, NAME_LEN);
        this.description = fixLength(description, DESC_LEN);
        this.id = fixLength(id, ID_LEN);
        this.cost = cost;
    }

    public Product() { } // Needed for reading

    /** Pad or trim string to fixed length */
    private String fixLength(String input, int length) {
        if (input == null) input = "";
        if (input.length() > length)
            input = input.substring(0, length);
        return String.format("%-" + length + "s", input);
    }

    /** Write binary record to RandomAccessFile */
    public void write(RandomAccessFile file) throws IOException {
        file.writeChars(this.name);
        file.writeChars(this.description);
        file.writeChars(this.id);
        file.writeDouble(this.cost);
    }

    /** Read one record from RandomAccessFile */
    public void read(RandomAccessFile file) throws IOException {
        this.name = readString(file, NAME_LEN);
        this.description = readString(file, DESC_LEN);
        this.id = readString(file, ID_LEN);
        this.cost = file.readDouble();
    }

    /** Read padded char array from file */
    private String readString(RandomAccessFile file, int length) throws IOException {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < length; i++)
            sb.append(file.readChar());
        return sb.toString().trim();
    }

    // Getters for display
    public String getName() { return name.trim(); }
    public String getDescription() { return description.trim(); }
    public String getId() { return id.trim(); }
    public double getCost() { return cost; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Cost: $%.2f | Desc: %s",
                getId(), getName(), getCost(), getDescription());
    }
}
