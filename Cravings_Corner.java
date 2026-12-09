
import java.util.Scanner;

public class Cravings_Corner {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int Customer_Choice;
        int Select_Food_Items;
        int Quantity;
        double Bill = 0;
        do {
            System.out.println("********* Welcome To Cravings_Corner *********");
            System.out.println("Menu");
            System.out.println("1. Starters");
            System.out.println("2. Main Course");
            System.out.println("3. Desserts");
            System.out.println("4. Quit");

            System.out.print("Select Your Cuisine: ");
            Customer_Choice = sc.nextInt();
            switch (Customer_Choice) {
                case 1:
                    System.out.println("***** STARTERS *****");
                    System.out.println("1. Chicken Manchurian:- Rs.220");
                    System.out.println("2. Chicken 65:- Rs.200");
                    System.out.println("3. Chicken Lollipop:- Rs.240");
                    System.out.println("4. Chicken Tikka:- Rs.280");
                    System.out.println("5. Chicken Seekh Kebab:- Rs.250");
                    System.out.println("6. Tandoori Chicken:- Rs.300");
                    System.out.println("7. Crispy Chicken:- Rs.220");
                    System.out.println("8. Chicken Pakora:- Rs.180");
                    System.out.println("9. Chicken Wings:- Rs.230");
                    System.out.println("10. Fish Fingers:- Rs.220");
                    System.out.println("11. Fish Tikka:- Rs.280");
                    System.out.println("12. Chilli Fish:- Rs.250");
                    System.out.println("13. Prawn Koliwada:- Rs.300");
                    System.out.println("14. Garlic Butter Prawns:- Rs.350");
                    System.out.println("15. Mutton Seekh Kebab:- Rs.320");

                    System.out.print("Select Food Item: ");
                    Select_Food_Items = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    Quantity = sc.nextInt();
                    switch (Select_Food_Items) {
                        case 1:
                            Bill += 220 * Quantity;
                            System.out.println("Chicken Manchurian Added!");
                            break;
                        case 2:
                            Bill += 200 * Quantity;
                            System.out.println("Chicken 65 Added!");
                            break;
                        case 3:
                            Bill += 240 * Quantity;
                            System.out.println("Chicken Lollipop Added!");
                            break;
                        case 4:
                            Bill += 280 * Quantity;
                            System.out.println("Chicken Tikka Added!");
                            break;
                        case 5:
                            Bill += 250 * Quantity;
                            System.out.println("Chicken Seekh Kebab Added!");
                            break;
                        case 6:
                            Bill += 300 * Quantity;
                            System.out.println("Tandoori Chicken Added!");
                            break;
                        case 7:
                            Bill += 220 * Quantity;
                            System.out.println("Crispy Chicken Added!");
                            break;
                        case 8:
                            Bill += 180 * Quantity;
                            System.out.println("Chicken Pakora Added!");
                            break;
                        case 9:
                            Bill += 230 * Quantity;
                            System.out.println("Chicken Wings Added!");
                            break;
                        case 10:
                            Bill += 220 * Quantity;
                            System.out.println("Fish Fingers Added!");
                            break;
                        case 11:
                            Bill += 280 * Quantity;
                            System.out.println("Fish Tikka Added!");
                            break;
                        case 12:
                            Bill += 250 * Quantity;
                            System.out.println("Chilli Fish Added!");
                            break;
                        case 13:
                            Bill += 300 * Quantity;
                            System.out.println("Prawn Koliwada Added!");
                            break;
                        case 14:
                            Bill += 350 * Quantity;
                            System.out.println("Garlic Butter Prawns Added!");
                            break;
                        case 15:
                            Bill += 320 * Quantity;
                            System.out.println("Mutton Seekh Kebab Added!");
                            break;
                        default:
                            System.out.println("Invalid Food Selection!");
                    }
                    break;
                case 2:
                    System.out.println("***** MAIN COURSE *****");
                    System.out.println("1. Chicken Biryani:- Rs.250");
                    System.out.println("2. Mutton Biryani:- Rs.320");
                    System.out.println("3. Butter Chicken:- Rs.300");
                    System.out.println("4. Chicken Handi:- Rs.280");
                    System.out.println("5. Chicken Kolhapuri:- Rs.290");
                    System.out.println("6. Chicken Tikka Masala:- Rs.300");
                    System.out.println("7. Chicken Kadai:- Rs.280");
                    System.out.println("8. Chicken Curry:- Rs.250");
                    System.out.println("9. Mutton Rogan Josh:- Rs.350");
                    System.out.println("10. Mutton Keema:- Rs.300");
                    System.out.println("11. Fish Curry:- Rs.280");
                    System.out.println("12. Fish Masala:- Rs.300");
                    System.out.println("13. Prawn Masala:- Rs.350");
                    System.out.println("14. Egg Curry:- Rs.180");
                    System.out.println("15. Chicken Fried Rice:- Rs.220");

                    System.out.print("Select Food Item: ");
                    Select_Food_Items = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    Quantity = sc.nextInt();
                    switch (Select_Food_Items) {
                        case 1:
                            Bill += 250 * Quantity;
                            System.out.println("Chicken Biryani Added!");
                            break;
                        case 2:
                            Bill += 320 * Quantity;
                            System.out.println("Mutton Biryani Added!");
                            break;
                        case 3:
                            Bill += 300 * Quantity;
                            System.out.println("Butter Chicken Added!");
                            break;
                        case 4:
                            Bill += 280 * Quantity;
                            System.out.println("Chicken Handi Added!");
                            break;
                        case 5:
                            Bill += 290 * Quantity;
                            System.out.println("Chicken Kolhapuri Added!");
                            break;
                        case 6:
                            Bill += 300 * Quantity;
                            System.out.println("Chicken Tikka Masala Added!");
                            break;
                        case 7:
                            Bill += 280 * Quantity;
                            System.out.println("Chicken Kadai Added!");
                            break;
                        case 8:
                            Bill += 250 * Quantity;
                            System.out.println("Chicken Curry Added!");
                            break;
                        case 9:
                            Bill += 350 * Quantity;
                            System.out.println("Mutton Rogan Josh Added!");
                            break;
                        case 10:
                            Bill += 300 * Quantity;
                            System.out.println("Mutton Keema Added!");
                            break;
                        case 11:
                            Bill += 280 * Quantity;
                            System.out.println("Fish Curry Added!");
                            break;
                        case 12:
                            Bill += 300 * Quantity;
                            System.out.println("Fish Masala Added!");
                            break;
                        case 13:
                            Bill += 350 * Quantity;
                            System.out.println("Prawn Masala Added!");
                            break;
                        case 14:
                            Bill += 180 * Quantity;
                            System.out.println("Egg Curry Added!");
                            break;
                        case 15:
                            Bill += 220 * Quantity;
                            System.out.println("Chicken Fried Rice Added!");
                            break;
                        default:
                            System.out.println("Invalid Food Selection!");
                    }
                    break;
                case 3:
                    System.out.println("***** DESSERTS *****");
                    System.out.println("1. Chocolate Lava Cake:- Rs.150");
                    System.out.println("2. Black Forest Pastry:- Rs.120");
                    System.out.println("3. Red Velvet Cake:- Rs.180");
                    System.out.println("4. Cheesecake:- Rs.200");
                    System.out.println("5. Chocolate Mousse:- Rs.130");
                    System.out.println("6. Caramel Custard:- Rs.100");
                    System.out.println("7. Kesar Kulfi:- Rs.90");
                    System.out.println("8. Mango Ice Cream:- Rs.100");
                    System.out.println("9. Strawberry Sundae:- Rs.140");
                    System.out.println("10. Tiramisu:- Rs.220");
                    System.out.println("11. Donut:- Rs.80");
                    System.out.println("12. Choco Brownie:- Rs.120");
                    System.out.println("13. Shahi Tukda:- Rs.150");
                    System.out.println("14. Rabri:- Rs.130");
                    System.out.println("15. Fruit Salad:- Rs.110");

                    System.out.print(" Select Food Item: ");
                    Select_Food_Items = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    Quantity = sc.nextInt();
                    switch (Select_Food_Items) {
                        case 1:
                            Bill += 150 * Quantity;
                            System.out.println("Chocolate Lava Cake Added!");
                            break;
                        case 2:
                            Bill += 120 * Quantity;
                            System.out.println("Black Forest Pastry Added!");
                            break;
                        case 3:
                            Bill += 180 * Quantity;
                            System.out.println("Red Velvet Cake Added!");
                            break;
                        case 4:
                            Bill += 200 * Quantity;
                            System.out.println("Cheesecake Added!");
                            break;
                        case 5:
                            Bill += 130 * Quantity;
                            System.out.println("Chocolate Mousse Added!");
                            break;
                        case 6:
                            Bill += 100 * Quantity;
                            System.out.println("Caramel Custard Added!");
                            break;
                        case 7:
                            Bill += 90 * Quantity;
                            System.out.println("Kesar Kulfi Added!");
                            break;
                        case 8:
                            Bill += 100 * Quantity;
                            System.out.println("Mango Ice Cream Added!");
                            break;
                        case 9:
                            Bill += 140 * Quantity;
                            System.out.println("Strawberry Sundae Added!");
                            break;
                        case 10:
                            Bill += 220 * Quantity;
                            System.out.println("Tiramisu Added!");
                            break;
                        case 11:
                            Bill += 80 * Quantity;
                            System.out.println("Donut Added!");
                            break;
                        case 12:
                            Bill += 120 * Quantity;
                            System.out.println("Choco Brownie Added!");
                            break;
                        case 13:
                            Bill += 150 * Quantity;
                            System.out.println("Shahi Tukda Added!");
                            break;
                        case 14:
                            Bill += 130 * Quantity;
                            System.out.println("Rabri Added!");
                            break;
                        case 15:
                            Bill += 110 * Quantity;
                            System.out.println("Fruit Salad Added!");
                            break;
                        default:
                            System.out.println("Invalid Food Selection!");
                    }
                    break;
                case 4:
                    System.out.println("***** THANK YOU! *****");
                    System.out.println("^^^^^ Visit Again ^^^^^");
                    System.out.println("Your Total Bill = Rs." + Bill);
                    break;
                default:
                    System.out.println("Invalid Selection");
            }
        } while (Customer_Choice != 4);
    }
}
