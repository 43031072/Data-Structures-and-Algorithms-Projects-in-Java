//Mafora KM
//43031072

import java.lang.*;
public class PhysicalityChange extends waterInspection{

    //subclass variables
    private int initialTemperature;

    private int finaleTemperature;

    //default constructor
    public PhysicalityChange(){
        this(" ", 0, 0, 0);
    }

    //Constructor with parameters
    public PhysicalityChange(String waterPhase, int temperature, int initial, int finale){
        super(waterPhase, temperature);
        setInitialTemperature(initial);
        setFinaleTemperature(finale);
    }

    //abstract method that convert temperature from degrees Celsius to Kelvin
    @Override
    public double changeUnit() {
        return 273 + getTemperature();
    }//2τfetch + τreturn

    //Accessor and mutators
    public void setInitialTemperature(int initial) {
        this.initialTemperature = initial;
    }//τfetch + τstore

    public void setFinaleTemperature(int finale) {
        this.finaleTemperature = finale;
    }//τfetch + τstore

    public int getInitialTemperature() {
        return initialTemperature;
    }//τfetch + τreturn

    public int getFinaleTemperature() {
        return finaleTemperature;
    }//τfetch + τreturn

    //Comparing final and initial temperature to tell the change of phases
    public String comparison(){
        if(getFinaleTemperature() < getInitialTemperature()){ //2τfetch + τ<
            if((getFinaleTemperature()-getInitialTemperature()) >= 0 && (getFinaleTemperature()-getInitialTemperature()) <= 100){//4τfetch + 2τ- + 2τ< 4τcall + Tget()
                return " the change from high temperature to low, And it is in liquid phase from vapour";//τfetch + τreturn
            }
            else if(Math.abs(getFinaleTemperature()-getInitialTemperature()) >= 0){//2τfetch + τ- + 2τcall + τ< + Tget()
                return " the change from high temperature to low, And it is in vapour phase from liquid";//τfetch + τreturn
            }
            else{
                return " This change is against chemistry!!";//τfetch + τreturn
            }
        }
        else{

            if((getFinaleTemperature()-getInitialTemperature()) <= 100 && Math.abs(getFinaleTemperature()-getInitialTemperature()) >= 0){//4τfetch + 2τ- + 2τ< 4τcall + Tget()
                return " the change from low temperature to high temperature, And it is in solid phase from liquid";//τfetch + τreturn
            }
            else if((getFinaleTemperature()-getInitialTemperature()) >= 100){//2τfetch + τ- + 2τcall + τ< + Tget()
                return " the change from low temperature to high temperature, And it is in vapour phase from liquid";//τfetch + τreturn
            }
            else{
                return " This change is against chemistry!!";//τfetch + τreturn
            }
        }
    }
    //Overriding toString method
    @Override
    public String toString(){
        return super.toString() + ", initial temperature " + getInitialTemperature() +
                ", final temperature " + getFinaleTemperature() + ", which is " + comparison() + "\n Temperature in Kelvin " + changeUnit();//4τfetch + τstore + 8τ+ + 5τcall + 2Tget() + TtoString() + Tcomparison + TchangeUnit()
    }
}
