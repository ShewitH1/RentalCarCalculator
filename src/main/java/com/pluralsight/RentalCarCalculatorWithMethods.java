package com.pluralsight;
import java.util.Scanner;

public class RentalCarCalculatorWithMethods {
    static final double priceOfBasicCarRentalPerDay = 29.99;
    static final double priceOfOptionTollTag = 3.95;
    static final double priceOfOptionGPS = 2.95;
    static final double priceOfOptionRoadsideAssistance = 3.95;
    static final float percentSurchargeForUnderage = 0.30f;
    static final int userAgeLimit = 25;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //What are my known values?


        //What values do I need to get from the user?
        System.out.print("When do you want to rent the car?");
        String pickupDate = scanner.nextLine();

        System.out.print("How many days do you need it:");
        int numberOfDays = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Do you want a toll tag (Y/N");
        boolean optionTollTag = scanner.nextLine().equalsIgnoreCase("y");

        System.out.print("Do you want a GPS (Y/N)");
        boolean optionGPS = scanner.nextLine().equalsIgnoreCase("y");

        System.out.print("Do you want Roadside Assistance (Y/N)");
        boolean optionRoadsideAssistance = scanner.nextLine().equalsIgnoreCase("y");
        ;

        System.out.print("How old are you?");
        int age = scanner.nextInt();
        scanner.nextLine();


        //What needs to be calculated?


        //Display the result.
        double basicRental = basicCarRentalAmount(numberOfDays);
        double extraOptions = calculateExtraOptions(numberOfDays, optionTollTag, optionGPS, optionRoadsideAssistance);
        double surChargeAmount = surcharge(age, basicRental);
        double totalAmount = calculateTotal(basicRental, extraOptions, surChargeAmount);


        System.out.println("Here is the quote for your rental:");
        System.out.println("Basic car Rental:" + basicRental);
        System.out.println("Options:" + extraOptions);
        System.out.println("Underage Surcharge: " + surChargeAmount);
        System.out.println("Total:" + totalAmount);

//        System.out.println("Here is the quote for your rental:");
//        System.out.printf("Basic car Rental:      %.2f\n", basicCarRentalAmount);
//        System.out.printf("Options:      %.2f\n", optionsAmount);
//        System.out.printf("Underage Surcharge:      %.2f\n", underageSurcharge);
//        System.out.printf("Total:      %.2f\n", totalCost);

    }

    //Methods
    public static double basicCarRentalAmount(int days) {
        return days + priceOfBasicCarRentalPerDay;
    }

    public static double calculateExtraOptions(int days, boolean tollTag, boolean gps, boolean roadside) {
        double optionPerDay = 0;

        if (tollTag) {
            optionPerDay += priceOfOptionTollTag;
        }
        if (gps) {
            optionPerDay += priceOfOptionGPS;
        }
        if (roadside) {
            optionPerDay += priceOfOptionRoadsideAssistance;
        }
        return optionPerDay * days;
    }

    public static double surcharge(int age, double basicRentalAmount) {
        double underageSurcharge = 0;

        if (age < userAgeLimit) {
            return basicRentalAmount * percentSurchargeForUnderage;
        }

        return 0;

    }

    public static double calculateTotal (double basicCarRentalAmount, double optionsAmount, double surcharge){

        return basicCarRentalAmount + optionsAmount + surcharge;
    }

}


//    public static void calculation(int numberOfDays, boolean optionTollTag, boolean optionGPS, int age){
//        double basicCarRentalAmount = numberOfDays * priceOfBasicCarRentalPerDay;

//        double optionPerdayCumulative = (optionTollTag) ? priceOfOptionTollTag : 0;
//        optionPerdayCumulative += (optionGPS) ? priceOfOptionGPS : 0;
//        double optionsAmount = optionPerdayCumulative * numberOfDays;
//
//        double underageSurcharge;
//        if(age < userAgeLimit){
//            underageSurcharge = basicCarRentalAmount * percentSurchargeForUnderage;
//        }
//        else{
//            underageSurcharge = 0;
//        }
//
//
//        double totalCost = basicCarRentalAmount + optionsAmount + underageSurcharge;
//    }
