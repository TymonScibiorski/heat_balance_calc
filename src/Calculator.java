import java.util.ArrayList;

public class Calculator {

    Body only_water(ArrayList<Body> bodies) { // considers cases with water exclusively, but can be used in cases where there is ice, but all the water needs to be simplified
        int numerator_temp = 0, combinedMasses = 0;

        for (Body body : bodies) {
            numerator_temp += body.temperatureC*body.massKg;
            combinedMasses += body.massKg;
        }

        return new Body(combinedMasses, numerator_temp/combinedMasses);
    }
}
