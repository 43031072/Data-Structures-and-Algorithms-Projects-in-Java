//Mafora KM
//43031072
//Assignment

import java.util.ArrayList;
import java.util.Comparator;
import java.util.*;

public class testMain {
    public static void main(String[] args){

        // physicality physic = new physicality();
        //  PhysicalityChange change = new PhysicalityChange();

        ArrayList<waterInspection> arrWaterIn = new ArrayList<>();

        arrWaterIn.add(new physicality("liquid", 34, 5.5, "square"));
        arrWaterIn.add( new physicality("solid", -10, 6.25, "cylinder"));
        arrWaterIn.add( new physicality("vapour", 100, 0.25, "balloon"));
        arrWaterIn.add( new PhysicalityChange("liquid", 25, 25, 0));
        arrWaterIn.add( new PhysicalityChange("solid", 0, 0, 50));
        arrWaterIn.add( new PhysicalityChange("vapour", 100, 100, 25));

        // Sort the ArrayList
        Collections.sort(arrWaterIn, Comparator.comparing(waterInspection::getTemperature));

        // Display the sorted information
        for (waterInspection item : arrWaterIn) {//same as for(int item = 0; item <= n; item++)
                                                 // τfetch + τstore
                                                 // (2τfetch + τ<)(n+2)
                                                 //(2τfetch + τstore + τ+)(n+1)
            System.out.println(item);
        }


        //method to display detailed method(tau-notation)

        System.out.println("\n\n===========================================================================================");
        System.out.println("*******************************Time Complexity*********************************************");
        System.out.println("===========================================================================================\n");

        //for parent class
        System.out.println("*******************************************************************************************");
        System.out.println("Detailed method results for child class(waterInspection):");

        System.out.println("\n24. τfetch + τstore");
        System.out.println("28. τfetch + τstore");
        System.out.println("32. τfetch + τreturn");
        System.out.println("37. τfetch + τreturn");
        System.out.println("Total = 4τfetch + 2τstore + 2τreturn");

        System.out.println("*******************************************************************************************");
        System.out.println("\nSimplified method results for parent class(waterInspection):");

        System.out.println("\n\n24. 2");
        System.out.println("28. 2");
        System.out.println("32. 2");
        System.out.println("37. 2");
        System.out.println("Total = 8");

        System.out.println("*******************************************************************************************");
        System.out.println("\nAsymptotic Analysis (Big Oh Notation) result for parent(waterInspection) = O(1)");

        //for subclass 1(physicality)
        System.out.println("===========================================================================================");
        System.out.println("*******************************************************************************************");
        System.out.println("\n\nDetailed method results for parent class(physicality):");

        System.out.println("\n25. 3τfetch + τ* + τcall + τreturn + TgetTemperature() + τ+");
        System.out.println("30. τfetch + τstore");
        System.out.println("34. τfetch + τstore");
        System.out.println("38. τfetch + τstore");
        System.out.println("44. τfetch + τstore");
        System.out.println("47. τfetch + τstore");
        System.out.println("50. τfetch + τstore");
        System.out.println("55. τfetch + τreturn");
        System.out.println("61. 4τfetch + τstore + 6τ+ + 4τcall + 2Tget() + TtoString() + TchangeUnit()");
        System.out.println("Total 14τfetch + 7τstore + τ* + 5τcall + Tget() + TtoString() + TchangeUnit() + TgetTemperature() + 2τreturn + 7τ+");

        System.out.println("\n*******************************************************************************************");
        System.out.println("Simplified method results for parent class(physicality):");

        System.out.println("\n25. 8");
        System.out.println("30. 2");
        System.out.println("34. 2");
        System.out.println("38. 2");
        System.out.println("44. 2");
        System.out.println("47. 2");
        System.out.println("50. 2");
        System.out.println("55. 2");
        System.out.println("61. 19");
        System.out.println("Total = 41");

        System.out.println("\n*******************************************************************************************");
        System.out.println("Asymptotic Analysis (Big Oh Notation) result for parent(physicality) = O(1)");


        //for subclass 1(PhysicalityChange)
        System.out.println("\n\n===========================================================================================");
        System.out.println("*******************************************************************************************");
        System.out.println("Detailed method results for parent class(physicality):");

        System.out.println("\n27. 2τfetch + τreturn");
        System.out.println("32. τfetch + τstore");
        System.out.println("36. τfetch + τstore");
        System.out.println("40. τfetch + τreturn");
        System.out.println("44. τfetch + τreturn");
        System.out.println("49. 2τfetch + τ<");
        System.out.println("50. 4τfetch + 2τ- + 2τ< 4τcall + Tget()");
        System.out.println("51. τfetch + τreturn");
        System.out.println("53. 2τfetch + τ- + 2τcall + τ< + Tget()");
        System.out.println("54. τfetch + τreturn");
        System.out.println("57. τfetch + τreturn");
        System.out.println("62. 4τfetch + 2τ- + 2τ< 4τcall + Tget()");
        System.out.println("63. τfetch + τreturn");
        System.out.println("65. 2τfetch + τ- + 2τcall + τ< + Tget()");
        System.out.println("66. τfetch + τreturn");
        System.out.println("69. τfetch + τreturn");
        System.out.println("76-77. 4τfetch + τstore + 5τcall + 2Tget() + TtoString() + Tcomparison + TchangeUnit() + 8τ+");
        System.out.println("Total = 30τfetch + 3τstore + 17τcall + 6Tget() + TtoString() + Tcomparison + TchangeUnit() + 9τreturn + 7τ< + 6τ- + 8τ+");


        System.out.println("\n*******************************************************************************************");
        System.out.println("Simplified method results for parent class(PhysicalityChange):");

        System.out.println("\n27. 3");
        System.out.println("32. 2");
        System.out.println("36. 2");
        System.out.println("40. 2");
        System.out.println("44. 2");
        System.out.println("49. 3");
        System.out.println("50. 13");
        System.out.println("51. 2");
        System.out.println("53. 7");
        System.out.println("54. 2");
        System.out.println("57. 2");
        System.out.println("62. 13");
        System.out.println("63. 2");
        System.out.println("65. 7");
        System.out.println("66. 2");
        System.out.println("69. 2");
        System.out.println("76-77. 23");
        System.out.println("Total = 89");

        System.out.println("\n*******************************************************************************************");
        System.out.println("Asymptotic Analysis (Big Oh Notation) result for parent(physicality) = O(1)");





        System.out.println("*******************************************************************************************");
        System.out.println("Detailed method results for child class(testMain):");

        System.out.println("\n28(a). τfetch + τstore");
        System.out.println("28(b). (2τfetch + τ<)(n+2)");
        System.out.println("28(c). (2τfetch + τstore + τ+)(n+1)");
        System.out.println("Total = 7τfetch + 2τstore + 2τ< + (n)(2τfetch + τ<) + (n)(2τfetch + τstore + τ+) τ+");

        System.out.println("*******************************************************************************************");
        System.out.println("\nSimplified method results for parent class(testMain):");

        System.out.println("\n28(a). 2");
        System.out.println("28(b). 3(n+2)");
        System.out.println("28(c). 4(n+1)");
        System.out.println("Total = 12 + 7n");

        System.out.println("*******************************************************************************************");
        System.out.println("\nAsymptotic Analysis (Big Oh Notation) result for parent(testMain) = O(n)");

    }
}
