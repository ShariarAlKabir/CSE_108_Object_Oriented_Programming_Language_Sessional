import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class RestaurantApp {
    private static final String INPUT_RESTAURANT_FILE_NAME = "D:/BUET/1-2/108/project/out/production/project/restaurant.txt";
    private static final String INPUT_FOOD_FILE_NAME="D:/BUET/1-2/108/project/out/production/project/menu.txt";
    static void displayMainMenu(){
        System.out.println("Main menu");
        System.out.println("1) Search Restaurants");
        System.out.println("2) Search Food Items");
        System.out.println("3) Add Restaurant");
        System.out.println("4) Add Food Item to the Menu");
        System.out.println("5) Exit System");
        System.out.println();
    }
    static void displayRestaurantSearchingOptions(){
        System.out.println("Restaurant Searching Options:");
        System.out.println("1) By Name");
        System.out.println("2) By Score");
        System.out.println("3) By Category");
        System.out.println("4) By Price");
        System.out.println("5) By Zip Code");
        System.out.println("6) Different Category Wise List of Restaurants");
        System.out.println("7) Back to Main Menu");
        System.out.println();
    }
    static void displayFoodItemSearchingOptions(){
        System.out.println("Food Item Searching Options:");
        System.out.println("1) By Name");
        System.out.println("2) By Name in a Given Restaurant");
        System.out.println("3) By Category");
        System.out.println("4) By Category in a Given Restaurant");
        System.out.println("5) By Price Range");
        System.out.println("6) By Price Range in a Given Restaurant");
        System.out.println("7) Costliest Food Item(s) on the Menu in a Given Restaurant");
        System.out.println("8) List of Restaurants and Total Food Item on the Menu");
        System.out.println("9) Back to Main Menu");
        System.out.println();
    }
    public static void main(String[] args)throws Exception {
        Scanner sc=new Scanner(System.in);
        int RestaurantId;
        double Score;
        String Name,Price,ZipCode,FoodCatagory;
        String[] Catagory=new String[3];
        double FoodPrice, upperrangefood,lowerrangefood;

        ResturantManager resturantManager=new ResturantManager();
        FileReader fr=new FileReader(INPUT_RESTAURANT_FILE_NAME);
        BufferedReader br=new BufferedReader(fr);
        while (true){
            String line= br.readLine();
            if(line==null){
                break;
            }
            String[] array=line.split(",",-1);
//            RestaurantId=Integer.parseInt(array[0]);
//            Name=array[1];
//            Score=Double.parseDouble(array[2]);
//            Price=array[3];
//            ZipCode=array[4];
//            for(int i=0;i<3;i++){
//                Catagory[i]=null;
//            }
//            Catagory[0]=array[5];
//            if(array[6]!=null) Catagory[1]=array[6];
//            if(array[7]!=null) Catagory[2]=array[7];
            resturantManager.addResturant(Integer.parseInt(array[0]),array[1],Double.parseDouble(array[2]),array[3],array[4],array[5],array[6],array[7]);
        }
        br.close();
        br=new BufferedReader(new FileReader(INPUT_FOOD_FILE_NAME));
        while (true){
            String line= br.readLine();
            if(line==null){
                break;
            }
            String[] array=line.split(",",-1);
            if(array.length==4){
                resturantManager.addFoodfromfile(Integer.parseInt(array[0]),array[1],array[2],Double.parseDouble(array[3]));
            }
            else if(array.length==5){
                resturantManager.addFoodfromfile(Integer.parseInt(array[0]),array[1],array[2]+array[3],Double.parseDouble(array[4]));
            }
        }
        br.close();
        int choicemain,choice1,restaurantId;
        int upperrange,lowerrange;
        String inputCatagory,restaurantName,restaurantPrice,Zipcode,Catagory1,Catagory2,Catagory3;
        double score;
        boolean mainmenu=true,restaurantsearch=true,foodsearch=true;
        while (mainmenu){
//            System.out.println("Main menu");
//            System.out.println("1) Search Restaurants");
//            System.out.println("2) Search Food Items");
//            System.out.println("3) Add Restaurant");
//            System.out.println("4) Add Food Item to the Menu");
//            System.out.println("5) Exit System");
//            System.out.println();
            displayMainMenu();
            choicemain=sc.nextInt();
            switch (choicemain){
                case 1:
                    //Search Restaurants
                    restaurantsearch=true;
                    while(restaurantsearch) {
                        displayRestaurantSearchingOptions();
                        choice1=sc.nextInt();
                        sc.nextLine();
                        switch (choice1) {
                            case 1:
                                //By Name
                                System.out.print("Enter restaurant name: ");
                                Name = sc.nextLine();
                                resturantManager.showRestaurantByName(Name);
                                break;
                            case 2:
                                //By Score
                                System.out.print("Enter upper range: ");
                                upperrange = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Enter lower range: ");
                                lowerrange = sc.nextInt();
                                sc.nextLine();
                                resturantManager.showRestaurantByScore(upperrange,lowerrange);
                                break;
                            case 3:
                                //By Category
                                System.out.print("Enter catagory: ");
                                inputCatagory = sc.nextLine();
                                resturantManager.showRestaurantsByCatagory(inputCatagory);
                                break;
                            case 4:
                                //By Price
                                System.out.print("Enter price: ");
                                String price= sc.nextLine();
                                resturantManager.showRestaurantsByPrice(price);
                                break;
                            case 5:
                                //By Zip Code
                                System.out.print("Enter Zip Code: ");
                                String zipcode=sc.nextLine();
                                resturantManager.showRestaurantByZipCode(zipcode);
                                break;
                            case 6:
                                //Different Category Wise List of Restaurants
                                resturantManager.CreateCatagory();
//                                resturantManager.showCatagory();
                                resturantManager.showCatagoryWiseResturant();
                                break;
                            case 7:
                                //Back to Main Menu
                                System.out.println("Returning to main menu");
                                System.out.println();
                                restaurantsearch=false;
                                break;
                            default:
                                System.out.println("Invalid input!!\nTry again");
                                System.out.println();
                                break;
                        }
                    }
                    break;
                case 2:
                    //Search Food Items
                    foodsearch=true;
                    while (foodsearch){
                        displayFoodItemSearchingOptions();
                        choice1=sc.nextInt();
                        sc.nextLine();
                        switch (choice1){
                            case 1:
                                System.out.print("Enter food name: ");
                                String foodname= sc.nextLine();
                                resturantManager.showFoodByName(foodname);
                                break;
                            case 2:
                                System.out.print("Enter food name: ");
                                String foodname1=sc.nextLine();
                                System.out.print("Enter restaurant name: ");
                                String restname=sc.nextLine();
                                resturantManager.showFoodByNameofaRestauranr(foodname1,restname);
                                break;
                            case 3:
                                System.out.print("Enter catagory: ");
                                String catagory=sc.nextLine();
                                resturantManager.showFoodIndexByCatagory(catagory);
                                break;
                            case 4:
                                System.out.print("Enter restaurant name: ");
                                String restname1=sc.nextLine();
                                System.out.print("Enter catagory: ");
                                String catagory1=sc.nextLine();
                                resturantManager.showFoodByCatagoryinRestaurant(catagory1,restname1);
                                break;
                            case 5:
                                System.out.print("Enter upper range: ");
                                upperrangefood=sc.nextDouble();
                                System.out.print("Enter lower range: ");
                                lowerrangefood=sc.nextDouble();
                                resturantManager.showFoodByPriceRange(upperrangefood,lowerrangefood);
                                break;
                            case 6:
                                System.out.print("Enter restaurant name: ");
                                restname=sc.nextLine();
                                System.out.print("Enter upper range: ");
                                upperrangefood=sc.nextDouble();
                                System.out.print("Enter lower range: ");
                                lowerrangefood=sc.nextDouble();
                                resturantManager.showFoodByPriceinRestaurant(restname,upperrangefood,lowerrangefood);
                                break;
                            case 7:
                                System.out.print("Enter restaurant name: ");
                                restname=sc.nextLine();
                                resturantManager.showCostliestFoodInRestaurant(restname);
                                break;
                            case 8:
                                resturantManager.showTotalFoodFromRestaurant();
                                break;
                            case 9:
                                System.out.println("Returning to main menu");
                                System.out.println();
                                foodsearch=false;
                                break;
                            default:
                                System.out.println("Invalid input!!\nTry again");
                                System.out.println();
                                break;
                        }
                    }
                    break;
                case 3:
                    //Add Restaurant
                    System.out.print("Enter restaurant Id: ");
                    restaurantId=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter restaurant name: ");
                    restaurantName=sc.nextLine();
                    System.out.print("Enter score: ");
                    score=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter price: ");
                    Price=sc.nextLine();
                    System.out.print("Enter zip code: ");
                    Zipcode=sc.nextLine();
                    System.out.print("Enter 1st catagory: ");
                    Catagory[0]=sc.nextLine();
                    System.out.print("Enter 2nd catagory(If have any): ");
                    Catagory[1]=sc.nextLine();
                    System.out.print("Enter 3rd catagory(If have any): ");
                    Catagory[2]=sc.nextLine();
                    resturantManager.addResturant(restaurantId,restaurantName,score,Price,Zipcode,Catagory[0],Catagory[1],Catagory[2]);
                    System.out.println("Restaurant addes successfully");
                    System.out.println();
                    break;
                case 4:
                    sc.nextLine();
                    //Add Food Item to the Menu
                    System.out.print("Enter restaurant name: ");
                    String restaurantName1=sc.nextLine();
                    System.out.print("Enter catagory: ");
                    Catagory1=sc.nextLine();
                    System.out.print("Enter food name: ");
                    Name=sc.nextLine();
                    System.out.print("Enter price: ");
                    double price=sc.nextDouble();
                    sc.nextLine();
                    int id=resturantManager.resIdFromName(restaurantName1);
                    if(id==-1){
                        System.out.println("Failure!");
                        break;
                    }
                    resturantManager.addFoodfromfile(id,Catagory1,Name,price);
                    System.out.println("Food added successfully");
                    System.out.println();
                    break;
                case 5:
                    //Exit System
                    BufferedWriter writer=new BufferedWriter(new FileWriter(INPUT_RESTAURANT_FILE_NAME));
                    for(int i=0;i<resturantManager.ResturantList.size();i++){
                        writer.write(resturantManager.ResturantList.get(i).getId()+","+resturantManager.ResturantList.get(i).getName()+","+resturantManager.ResturantList.get(i).getScore()+","+resturantManager.ResturantList.get(i).getPrice()+","+resturantManager.ResturantList.get(i).getZipCode()+","+resturantManager.ResturantList.get(i).getCatagory()[0]+","+resturantManager.ResturantList.get(i).getCatagory()[1]+","+resturantManager.ResturantList.get(i).getCatagory()[2]+"\n");
                    }
                    writer.close();
                    writer=new BufferedWriter(new FileWriter(INPUT_FOOD_FILE_NAME));
                    for (int i=0;i<resturantManager.FoodList.size();i++){
                        writer.write(resturantManager.FoodList.get(i).getResturantId()+","+resturantManager.FoodList.get(i).getCatagory()+","+resturantManager.FoodList.get(i).getName()+","+resturantManager.FoodList.get(i).getPrice()+"\n");
                    }
                    writer.close();
                    mainmenu=false;
                    break;
                default:
                    System.out.println("Invalid input!\nTry again");
                    System.out.println();
                    break;
            }

        }
    }
}
