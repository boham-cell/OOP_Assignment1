import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args) {
    //declaration of variables
        String name;
        int age;
        double height;
        double weight;
        int jerseyNo;
        String category = "";
        boolean eligibility;
        String finalStatus;


        Scanner scanner = new Scanner(System.in);
        //collecting data from users 
        System.out.println("Enter your name: ");
        name= scanner.nextLine();

        System.out.println("Enter your age: ");
        age= scanner.nextInt();
       
        System.out.println("Enter your height(in meters): ");
        height=scanner.nextDouble();
        
        System.out.println("Enter your weight(in pounds): ");
        weight=scanner.nextDouble();
        
        System.out.println("Enter your jersey number: ");
        jerseyNo =scanner.nextInt();

        //declaring values for pound and meter
        final double POUND = 0.45359237;
        final int METER = 100;

        //converting height to cm
        double playerWeight = weight*POUND; //weight in kg
        double playerHeight = height*METER; //height in centimeters


        //rounding weight to kilograms using casting 
        long roundedWeight = Math.round(playerWeight);
        System.out.println("The rounded weight in kg is: " + roundedWeight + " kg.");

        //printing player's age 
        System.out.println("The player is: " + age + " years.");
        int newAge = ++age;
        System.out.println("The player's incremented age is: " + newAge);

        //simulating penalty with jersey number 
        int reducedJerseyNo = --jerseyNo;
        System.out.println("The player's decremented jersey number is: " + reducedJerseyNo);

        //checking player eligibility
        if (!(age >= 18 && age < 35 || roundedWeight < 90)) {
            eligibility = true;
            System.out.println("Not Eligible");
        } else {
            eligibility = false;
            System.out.println("Player has a problem (either too young or too heavy)");
            System.out.println("Eligible");
        }

        //categorizing players by age
        if (age<20) {
            category = "Rising Star";
        } else if (age > 20 && age < 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }
        System.out.println("Player is in category: " + category);

        //assigning position based on jersey number
        System.out.println("Enter a player's jersey number: ");
        
        int playerNumber = scanner.nextInt();
        
        switch (playerNumber) {
            case 1: 
                System.out.println("Position: Goalkeeper");
                break;
            case 2:
            case 5:  
                System.out.println("Position: Defender");
                break;
            case 6: 
            case 8:
                System.out.println("Position: Midfielder");
                break;
            case 7: 
            case 11: 
                System.out.println("Position: Winger");
                break;
            case 9: 
                System.out.println("Position: Striker");
                break;
            case 10: 
                System.out.println("Position: Playmaker");
                break;
            default: 
                System.out.println("Player position not known");
        }
       
        //selecting players for starting lineup
        if (category.equals("Prime Player")) {
            if (roundedWeight < 80) {
                System.out.println("Player is in starting lineup");
            }
        } else {
            System.out.print("Player is not in starting lineup");
        }

        if (eligibility) {
            finalStatus = "Play";
        } else {
            finalStatus = "Rest";
        }
        System.out.print("Final Status of player: " + finalStatus);

        //printing outputs
        
        scanner.close();    
    }
}
