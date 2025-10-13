import java.util.ArrayList;

public class Calculator {

    Body inpOne_stateOfMatter(ArrayList<Body> bodies) { // considers cases with one state of matter exclusively, good for simplifications.
        int numerator_temp = 0, combinedMasses = 0;

        for (Body body : bodies) {
            numerator_temp += body.temperatureC*body.massKg;
            combinedMasses += body.massKg;
        }

        return new Body(combinedMasses, numerator_temp/combinedMasses);
    }


    /*
    Data:
    Specific heat capacity of water = 4200 J/kgK
    Specific heat capacity of ice = 2100 J/kgK
    Latent heat of fusion for ice = 334 000 J/kgK
     */
}
