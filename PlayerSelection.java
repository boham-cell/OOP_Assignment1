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
        String playerEligibility;
        String finalStatus;
        String lineUp;
        String attackerJersey;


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
        if (age >= 18 && age < 35 || roundedWeight < 90) {
            eligibility = true;
            playerEligibility = "Eligible";
            System.out.println("Eligible");
        } else {
            eligibility = false;
            playerEligibility = "Not Eligible";
            System.out.println("Player has a problem (either too young or too heavy)");
            System.out.println("Not Eligible");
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
        String position = "";
        switch (playerNumber) {
            case 1: 
                attackerJersey = "No";
                position = "Goalkeeper";
                System.out.println("Position: Goalkeeper");
                break;
            case 2:
            case 5: 
                attackerJersey = "No"; 
                position = "Defender";
                System.out.println("Position: Defender");
                break;
            case 6: 
            case 8:
                attackerJersey = "No";
                position = "Midfielder";
                System.out.println("Position: Midfielder");
                break;
            case 7: 
            case 11: 
                attackerJersey = "Yes";
                position = "Winger";
                System.out.println("Position: Winger");
                break;
            case 9: 
                attackerJersey = "Yes";
                position = "Striker";
                System.out.println("Position: Striker");
                break;
            case 10: 
                attackerJersey = "Yes";
                position = "Playmaker";
                System.out.println("Position: Playmaker");
                break;
            default: 
                attackerJersey = "No";
                System.out.println("Player position not known");
        }
       
        //selecting players for starting lineup
        boolean lineUpDecision = false;
        if (category.equals("Prime Player")) {
            if (roundedWeight < 80) {
                lineUpDecision = true;
                lineUp = "In starting lineup";
                System.out.println("Player is in starting lineup");
            } else {
                lineUpDecision= false;
                lineUp = "Not in starting lineup";
                System.out.print("Player is not in starting lineup");
            }
        } else {
            lineUpDecision= false;
            lineUp = "Not in starting lineup";
            System.out.println("Player is not in starting lineup");
        }

        if (eligibility) {
            finalStatus = "Play";
        } else {
            finalStatus = "Rest";
        }
        System.out.println("Final Status of player: " + finalStatus);

        //printing outputs
        System.out.println("-----PLAYER REPORT-----");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + Math.round(playerHeight) + "cm" + " [" + category + "]");
        System.out.println("Weight: " + roundedWeight + "kg");
        System.out.println("Jersey: " + jerseyNo);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + attackerJersey);
        System.out.println("Eligibility: " + playerEligibility);
        System.out.println("Lineup Decision: " + lineUp);
        System.out.println("Final Decision: " + finalStatus);

        scanner.close();    
    }
}
