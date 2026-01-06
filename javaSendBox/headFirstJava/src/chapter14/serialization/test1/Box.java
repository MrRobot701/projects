package chapter14.serialization.test1;

//import java.io.Serial;
import java.io.Serializable;

public class Box implements Serializable {

    //@Serial
    private static final long serialVersionUID = 8267462128465794253L;

    transient private final String shtick = "Wow transient" + " ";
    public final int id;
    public int width;
    protected int height;
    private boolean hasUID;

    public Box(int id) {
        this.id = id;
        //shtick = "Wow transient";
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getShtick() {
        return shtick;
    }

    public int getId() {
        return id;
    }

    public boolean hasUID() {
        return hasUID;
    }

    public void setHasUID(boolean hasUID) {
        this.hasUID = hasUID;
    }

    @Override
    public String toString() {
        return "Box{" +
                "width=" + width +
                ", height=" + height +
                ", shtick=" + shtick +
                ", id=" + id +
                '}';
    }
}
