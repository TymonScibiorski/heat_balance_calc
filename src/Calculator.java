import java.util.ArrayList;

public class Calculator {

    Body only_water(ArrayList<Body> bodies) {
        int numerator_temp = 0, combinedMasses = 0;

        for (Body body : bodies) {
            numerator_temp += body.temperatureC*body.massKg;
            combinedMasses += body.massKg;
        }

        return new Body(combinedMasses, numerator_temp/combinedMasses);
    }
}
