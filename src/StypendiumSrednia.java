import java.io.Serializable;

public class StypendiumSrednia implements ObliczanieStypendium, Serializable {
    public int obliczStypendium(Student student) {
        //System.out.println("SREDNIA STUDENTA:" + srednia);
        double srednia = student.getSrednia();
        if(srednia<4.0) {
            return 0;
        }
        else if(srednia<=4.5) {
            return 1000;
        }
        else if(srednia>4.5) {
            return 5000;
        }
        return 0;
    }
}
