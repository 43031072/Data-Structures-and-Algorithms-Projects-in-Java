//Mafora KM
//43031072
// Sub class that extends the super class
public class physicality extends waterInspection{
    //Variables for subclass
    private double mass;

    private String shapeAccumulation;

    //Default constructor
    public physicality(){
        this(" ", 0, 0.0, " ");
    }

    //Constructor, instance of a class that initialize the attributes
    public physicality(String waterPhase, int temperature, double mass, String shape){
        super(waterPhase, temperature);
        setMass(mass);
        setShapeAccumulation(shape);
    }

    //abstract method for changing temperature into Fahrenheit
    @Override
    public double changeUnit() {
        return (1.8*(getTemperature()) + 32);
    }//3τfetch + τ* + τcall + τreturn + TgetTemperature() + τ+

    //Accessors and mutator
    public void setMass(double mass){
        this.mass = mass;
    }//τfetch + τstore

    public void setShapeAccumulation(String shape){
        this.shapeAccumulation = shape;
    }//τfetch + τstore

    public double getMass() {
        return mass;
    }//τfetch + τreturn

    public String getShapeAccumulation() {

        if( super.getWaterPhase().equals("liquid") ){
            shapeAccumulation = " That of the container that it is in.";//τfetch + τstore
        }
        else if(getWaterPhase().equals("solid")){
            shapeAccumulation = " Only the container it frozed in.";//τfetch + τstore
        }
        else if(getWaterPhase().equals("vapour")){
            shapeAccumulation = " not specified but it fill the space of the container.";//τfetch + τstore
        }
        else{
            System.out.println("The pharse is not recognised!!");
        }
        return shapeAccumulation;//τfetch + τreturn
    }

    //Overriding toString method
    @Override
    public String toString(){
        return super.toString() + ", mass of the the phase " + getMass() + " shape formed is " + getShapeAccumulation() + "\nThe temperature in Fahrenheit " + changeUnit();//4τfetch + τstore + 6τ+ + 4τcall + 2Tget() + TtoString() + TchangeUnit()
    }
}
