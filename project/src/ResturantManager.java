import java.util.ArrayList;
import java.util.List;

public class ResturantManager {
     List<Restaurant> ResturantList = new ArrayList<>();
     List<String> CatagoryList=new ArrayList<>();
     List<FoodObjects> FoodList=new ArrayList<>();
//    boolean isResturantId(int resturantId){
//        for
//    }
private int returnResturantIndexByName(String Name){
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).getName().equals(Name)){
            return i;
        }
    }
    return -1;
}
private int[] returnResturantIndexarrayByName(String Name){
        int[] array=new int[ResturantList.size()+1];
        int j=1;
        for(int i=0;i<ResturantList.size();i++){
            if(ResturantList.get(i).getName().toLowerCase().contains(Name.toLowerCase())){
                array[j]=i;
                j++;
            }
        }
        j--;
        array[0]=j;
        return array;
}
int resIdFromName(String Name){
    int index=returnResturantIndexByName(Name);
    if(index==-1){
        return -1;
    }
    return ResturantList.get(index).getId();
}
void showRestaurantByName(String Name){
    int[] array=returnResturantIndexarrayByName(Name);
    if(array[0]==0){
        System.out.println("No such food item with this name");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showInTerminal(array[i]);
    }
    System.out.println();
}

private void showInTerminal(int index){
    System.out.println("Id: "+ResturantList.get(index).getId());
    System.out.println("Name: "+ResturantList.get(index).getName());
    System.out.println("Score: "+ResturantList.get(index).getScore());
    System.out.println("Price: "+ResturantList.get(index).getPrice());
    System.out.println("Zip Code: "+ResturantList.get(index).getZipCode());
    System.out.println("Catagories: ");
    for(int i=0;i<3;i++){
        if(ResturantList.get(index).getCatagory()[i].length()==0){
            System.out.println();
            return;
        }
        System.out.println(ResturantList.get(index).getCatagory()[i]);
    }
    System.out.println();

}
int[] returnResturantsIndexByScore(int upperlimit,int lowerlimit){
    int[] array=new int [ResturantList.size()+1];
    int j=1;
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).getScore()<=upperlimit&&ResturantList.get(i).getScore()>=lowerlimit){
            array[j]=i;
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;
}
void showRestaurantByScore(int upperlimit,int lowerlimit){
    int[] array=returnResturantsIndexByScore(upperlimit,lowerlimit);
    if(array[0]==0){
        System.out.println("No such restaurant with this score range");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showInTerminal(array[i]);
    }
}
private int[] returnResturantsIndexByCatagory(String Catagory){
    int[] array=new int[ResturantList.size()+1];
    int j=1;
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).machedCatagory(Catagory)){
            array[j]=i;
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;
}
void showRestaurantsByCatagory(String Catagory){

    int[] array = returnResturantsIndexByCatagory(Catagory);
    if (array[0] == 0) {
        System.out.println("No such restaurant with this category");
        System.out.println();
        return;
    }
    for (int i = 1; i <= array[0]; i++) {
        showInTerminal(array[i]);
    }
}
private int[] returnResturantsIndexByPrice(String Price){
    int[] array=new int[ResturantList.size()+1];
    int j=1;
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).getPrice().equals(Price)){
            array[j]=i;
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;
}
void showRestaurantsByPrice(String Price){
    int[] array=returnResturantsIndexByPrice(Price);
    if(array[0]==0){
        System.out.println("No such restaurant with this price");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showInTerminal(array[i]);
    }
}
//int[] returnResturantsIndexByZipCode(String Zipcode){
//    int[] array=new int[ResturantList.size()+1];
//    int j=1;
//    for(int i=0;i<ResturantList.size();i++){
//        if(ResturantList.get(i).getZipCode().equals(Zipcode)){
//            array[j]=i;
//            j++;
//        }
//    }
//    j--;
//    array[0]=j;
//    return array;
//}
private int resturantIndexByZipCode(String Zipcode){
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).getZipCode().equals(Zipcode)){
            return i;
        }
    }
    return -1;
}
void showRestaurantByZipCode(String Zipcode){
    int index=resturantIndexByZipCode(Zipcode);
    if(index==-1){
        System.out.println("No such restaurant with this zip code");
        System.out.println();
        return;
    }
    showInTerminal(index);
}
void createCatagory(){
    for(int i=0;i<ResturantList.size();i++){
        for(int j=0;j<3;j++){
            if(ResturantList.get(i).getCatagory()[j].length()!=0){
                for(int k=0;j<CatagoryList.size();k++){
                    if(!ResturantList.get(i).getCatagory()[j].equals(CatagoryList.get(k))){
                        CatagoryList.add(ResturantList.get(i).getCatagory()[j]);
                        System.out.println("calling");
                    }
             }
            }
        }
    }
}
void CreateCatagory(){
    for(int i=0;i<ResturantList.size();i++){
        String[] str=new String[3];
        str=ResturantList.get(i).getCatagory();
        for(int j=0;j<3;j++){
            boolean find=false;
            for(int k=0;k<CatagoryList.size();k++){
                if(str[j].equals(CatagoryList.get(k))){
                    find=true;
                }
            }
            if(!find){
                CatagoryList.add(str[j]);
            }
        }
    }
}
void showCatagory(){
    for(int i=0;i<CatagoryList.size();i++){
        System.out.println(CatagoryList.get(i));
    }
}
void showCatagoryWiseResturant(){
    for(int i=0;i<CatagoryList.size();i++){
        System.out.println(CatagoryList.get(i)+": ");
        for(int j=0;j<ResturantList.size();j++){
            if(ResturantList.get(j).machedCatagory(CatagoryList.get(i))){
                System.out.print(ResturantList.get(j).getName());;
            }
        }
        System.out.println();
        System.out.println();
    }
}
//void showFoodByName(String Name){
//    boolean notfound=true;
//    for(int i=0;i<FoodList.size();i++){
//        if(FoodList.get(i).getName().equals(Name)){
//            FoodList.get(i).showFood();
//            notfound=false;
//        }
//    }
//    if(notfound){
//        System.out.println("No such food item this name");
//    }
//}
private void showFoodDetailInTerminal(int index){
    System.out.println("Name: "+FoodList.get(index).getName());
    System.out.println("Restaurant Id: "+FoodList.get(index).getResturantId());
    System.out.println("Catagory: "+FoodList.get(index).getCatagory());
    System.out.println("Price: "+FoodList.get(index).getPrice());
    System.out.println();
}
private int foodIndexByName(String Name){
    for(int i=0;i<FoodList.size();i++){
        if(FoodList.get(i).getName().equals(Name)){
            return i;
        }
    }
    return -1;
}
    private int[] foodIndexArrayByName(String Name){
    int[] array=new int[FoodList.size()+1];
    int j=1;
        for(int i=0;i<FoodList.size();i++){
            if(FoodList.get(i).getName().toLowerCase().contains(Name.toLowerCase())){
                array[j]=i;
                j++;
            }
        }
        array[0]=--j;
        return array;
    }
void showFoodByName(String Name){
    int[] array=foodIndexArrayByName(Name);
    if(array[0]==0){
        System.out.println("No such food item with this name");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
    System.out.println();
}
private int[] FoodIndexByCatagory(String Catagory){
    int[] array=new int[FoodList.size()+1];
    int j=1;
    for(int i=0;i<FoodList.size();i++){
        if(FoodList.get(i).getCatagory().equals(Catagory)){
            array[j]=i;
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;
}
void showFoodIndexByCatagory(String Catagory){
    int[] array=FoodIndexByCatagory(Catagory);
    if(array[0]==0){
        System.out.println("No such food item with this category");
        System.out.println();
        return;
    }
    for (int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
}
private int FoodindexByNameinaGivenResturant(String Food, String Restaurant){
//    boolean notfound=true;
    boolean notfindfood=true;
    String resname;
    int i;
    for( i=0;i<FoodList.size();i++){
        if(FoodList.get(i).getName().equals(Food)){
            resname=FoodList.get(i).getName();
            notfindfood=false;
            break;
        }
    }
    if(!notfindfood){
        for(int j=0;j<ResturantList.size();j++){
            if(ResturantList.get(j).getName().equals(Restaurant)){
                return i;
            }
        }
    }
    return -1;
}
void showFoodByNameofaRestauranr(String Food,String Restaurant){
    int index=FoodindexByNameinaGivenResturant(Food,Restaurant);
    if(index==-1){
        System.out.println("No such food item with this name on the menu of this restaurant");
        System.out.println();
        return;
    }
    showFoodDetailInTerminal(index);
}
private int[] foodIndexByCatagoryinaResturants(String Catagory,String ResturantName){
    int[] foodbycatagory=FoodIndexByCatagory(Catagory);
    int[] array=new int[foodbycatagory.length+1];
    int j=1;
    int restid=resIdFromName(ResturantName);
//    for(int i=0;i<ResturantList.size();i++){
//        if(ResturantList.get(i).getName().equals(ResturantName)){
//            restid=ResturantList.get(i).getId();
//            break;
//        }
//    }
//    for(int i=0;i<foodbycatagory.length;i++){
//        if(FoodList.get(i).getResturantId()==restid){
//            System.out.println(i);
//            array[j]=i;
//            j++;
//        }
//    }
    for(int i=1;i<=foodbycatagory[0];i++){
        if(FoodList.get(foodbycatagory[i]).getResturantId()==restid){
            array[j]=i;
            j++;
        }
    }
    System.out.println("hiiiiii");
    j--;
    array[0]=j;
    for(int i=0;i<=j;i++){
        System.out.println(array[i]);
    }
    return array;
}
void showFoodByCatagoryinRestaurant(String Catagory,String Restaurant){
    int[] array=foodIndexByCatagoryinaResturants(Catagory,Restaurant);
    if(array[0]==0){
        System.out.println("No such food item with this category on the menu of this restaurant");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
}
private int[] foodIndexByPriceRance(double upper,double lower){
    int[] foodarray=new int[FoodList.size()+1];
    int j=1;
    for(int i=0;i<FoodList.size();i++){
        if(!(FoodList.get(i).Price<lower)&&!(FoodList.get(i).Price>upper)){
            foodarray[j]=i;
            j++;
        }
    }
    j--;
    foodarray[0]=j;
    return foodarray;
}
void showFoodByPriceRange(double upper,double lower){
    int[] array=foodIndexByPriceRance(upper,lower);

    if(array[0]==0){
        System.out.println("No such food item with this price range");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
//    System.out.println(array[0]);
}
private int[] foodIndexByPriceinResturant(String restname,double upper,double lower){
    int restid=-1;
    for(int i=0;i<ResturantList.size();i++){
        if(ResturantList.get(i).getName().equals(restname)){
            restid=ResturantList.get(i).getId();
            break;
        }
    }
    int[] arrayindex=foodIndexByPriceRance(upper,lower);
    int[] array=new int[arrayindex[0]+1];
    int j=1;
    for(int i=1;i<=arrayindex[0];i++){
        if(FoodList.get(arrayindex[i]).ResturantId==restid){
            array[j]=arrayindex[i];
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;
}
void showFoodByPriceinRestaurant(String restaurantName,double upper,double lower){
    int[] array=foodIndexByPriceinResturant(restaurantName,upper,lower);
    if(array[0]==0){
        System.out.println("No such food item with this price range on the menu of this restaurant");
        System.out.println();
        return;
    }
    for(int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
}
private int[] costliestFoodinaResturant(String restname){
    int restid=resIdFromName(restname);
    double maxPrice=0;
//    for(int i=0;i<ResturantList.size();i++){
//        if(ResturantList.get(i).getName().equals(restname)){
//            restid=ResturantList.get(i).getId();
//        }
//    }

    int i;
    for( i=0;i<FoodList.size();i++){
        if(FoodList.get(i).getResturantId()==restid){
            maxPrice=FoodList.get(i).getPrice();
            break;
        }
    }
    for(int k=0;k<FoodList.size();k++){
        if(FoodList.get(k).getPrice()>maxPrice){
            maxPrice=FoodList.get(k).getPrice();
        }
    }
    int[] array=new int[FoodList.size()+1];
    int j=1;
    for(int k=0;k<FoodList.size();k++){
        if(FoodList.get(k).getPrice()==maxPrice){
            array[j]=k;
            j++;
        }
    }
    j--;
    array[0]=j;
    return array;

}
void showCostliestFoodInRestaurant(String restname){
    int[] array=costliestFoodinaResturant(restname);
    for(int i=1;i<=array[0];i++){
        showFoodDetailInTerminal(array[i]);
    }
}
int totalFoodFromRestaurant(int restid){
    int count=0;
    for(int i=0;i<FoodList.size();i++){
        if(FoodList.get(i).getResturantId()==restid){
            count++;
        }
    }
    return count;
}
int[] indexTotalFoodFromRestaurant(){
    int[] array=new int[ResturantList.size()];
    int count;
    for(int i=0;i<ResturantList.size();i++){
        count=totalFoodFromRestaurant(ResturantList.get(i).getId());
        array[i]=count;
    }
    return array;
}
void showTotalFoodFromRestaurant(){
    int[] array=indexTotalFoodFromRestaurant();
    for(int i=0;i<ResturantList.size();i++){
        System.out.println(ResturantList.get(i).getName()+": "+array[i]);
    }
    System.out.println();
}
void addResturant(int Id, String Name, double Score, String Price, String ZipCode, String Catagory1,String Catagory2,String Catagory3 ){
    Restaurant restaurant=new Restaurant(Id,Name,Score,Price,ZipCode,Catagory1,Catagory2,Catagory3);
    ResturantList.add(restaurant);
}

void addFoodfromfile(int RestaurantId,String Catagory,String Name,double Price){
    FoodObjects food=new FoodObjects(RestaurantId,Catagory,Name,Price);
    FoodList.add(food);
}
boolean addFood(String restaurantName, String Catagory, String Name, double Price){
    int restaurantID=ResturantList.get(returnResturantIndexByName(Name)).getId();
    if(restaurantID!=-1){
        FoodObjects food=new FoodObjects(restaurantID,Catagory,Name,Price);
        FoodList.add(food);
        return true;
    }
    return  false;
}

}
