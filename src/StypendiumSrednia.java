import java.io.Serializable;

public class StypendiumSrednia implements ObliczanieStypendium, Serializable {
    public int obliczStypendium(Student student) {
        double srednia = 0;
        Przedmiot[] przedmioty = student.getPrzedmioty();
        for(Przedmiot p: przedmioty) {
            int o = p.getOcenaKoncowa();
            if(o!=-1) {
                srednia+=o;
            }
        }
        srednia/=przedmioty.length;
        //System.out.println("SREDNIA STUDENTA:" + srednia);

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
