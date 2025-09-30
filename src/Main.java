import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        InputManagement test = new InputManagement();
        ArrayList<Body> temporal = InputManagement.out();
        for (Body b : temporal) {
            System.out.println(b.toString());
        }
    }
}



/*
This project is a calculator.

INPUT:
List of water in different states of matter, with temperature and mass to one unit.

OUTPUT:
When all the inputs reach equilibrium, what will be the outcome temperature and mass of the result. Ignores the surrounding factors.
Possible features to add later:
Does all the ice melt?
How long does the process take (in seconds)?
Version two: with other bodies, with ready options and a möglichkeit choose/input the specific heat of the substance by the user.

Input method. Take in a list, that will represent the "bodies" involved, z. B:.
Temperature1, Mass1; Temperature2, Mass2; und so weiter.

Class "body" with mass and temperature. State of matter can be calculated with the temperature, unless it's zero. Then it's unknown.

Ice has different specific heat to water, almost two times smaller. Remember about the heat required to melt ice.

 */