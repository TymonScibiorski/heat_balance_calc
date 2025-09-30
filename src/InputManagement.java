import java.util.ArrayList;
import java.util.Scanner;

public class InputManagement {
    public static ArrayList<Body> out(){
        InputManagement in = new InputManagement();
        return in.conditionInput(in.inputTaking());
    }

    String inputTaking(){
        Scanner myObj = new Scanner(System.in);
        System.out.println("Podaj ciala i ich masy, w formacie \"Temperature1, Mass1; Temperature2, Mass2;\"");
        return myObj.nextLine();
    }

    ArrayList<Body> conditionInput(String input){
        String[] dataForBodies = input.split(";");
        ArrayList<Body> bodies = new ArrayList<>();

        for (String dataLine : dataForBodies){
            String[] massTemp = dataLine.split(",");
            Integer mass = Integer.parseInt(massTemp[0]);
            Integer temp = Integer.parseInt(massTemp[1]);

            bodies.add(new Body(mass, temp));
        }
        return bodies;
    }
}
