//Mafora KM
//43031072
/*This is my abstract super  class */
public abstract class waterInspection {
//super class variables
    private String waterPhase;
    private int temperature;

    //default constructor
    protected waterInspection(){
        this(" ", 0);
    }

    //Constructor with parameters to initialize the attributes
    protected waterInspection(String phase, int temp){
        setWaterPhase(phase);
        setTemperature(temp);
    }

    public abstract double changeUnit();

    //Accessor and mutators for the super class variables
    public void setWaterPhase(String phase){
        this.waterPhase = phase;
    } //τfetch + τstore

    public void setTemperature(int temp){
        this.temperature = temp;
    }//τfetch + τstore

    public String getWaterPhase(){
        return waterPhase;
    }//τfetch + τreturn

    public int getTemperature(){
        return temperature;
    }//τfetch + τreturn

    //The toString method to format the output
    public String toString(){
        return "phase of water, " + getWaterPhase() + ", temperature " + getTemperature();//4τfetch + τstore + 3τ+ + 2τcall + 2Tget()
    }
}