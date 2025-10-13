public class Body {
    Integer massKg;
    Integer temperatureC;
    int temperatureK;
    int heatForOneDegree;
    int heatForMelt;
    String stateOfMatter;


    public Body(int mass, int temperatureC) {
        this.massKg = mass;
        this.temperatureC = temperatureC;
        setTemperatureK();
        setHeatForOneDegree();
        setHeatForMelt();
        setStateOfMatter();
    }

    void setTemperatureK() {
        this.temperatureK = temperatureC+273;
    }

    void setHeatForOneDegree(){
        this.heatForOneDegree = heatForOneDegree();
    }
    int heatForOneDegree(){
        if (isWater()) {
            return massKg * 4200;
        }
        return massKg * 2100;
    }

    void setHeatForMelt(){
        this.heatForMelt = heatForMelt();
    }
    int heatForMelt(){
        if (isIce()) {
            heatForMelt = massKg*334000;
        }
        return 0;
    }

    void setStateOfMatter() {
        this.stateOfMatter = decideStateOfMatter();
    }
    String decideStateOfMatter(){
        if (isWater()){
            return "water";
        }
        return "ice";
    }
    boolean isWater(){
        return temperatureC > 0;
    }
    boolean isIce(){
        return temperatureC < 0;
    }
}
