import java.io.Serializable;

public class ZwykleStypendium implements ObliczanieStypendium, Serializable {
    @Override
    public int obliczStypendium(Student student) {
        return 600;
    }
}
