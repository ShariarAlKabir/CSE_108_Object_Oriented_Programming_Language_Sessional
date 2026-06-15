import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    int Id;
    String Name;
    double Score;
    String Price;
    String ZipCode;
//    String[] Catagories=new String[3];
    List<FoodObjects> Foodlist = new ArrayList<>();
    String[] Catagory=new String[3];
    Restaurant(int Id, String Name,double Score,String Price,String Zipcode,String Catagory1,String Catagory2,String Catagory3){
        this.Id=Id;
        this.Name=Name;
        this.Score=Score;
        this.Price=Price;
        this.ZipCode=Zipcode;
        String[] cat=new String[3];
        cat[0]=Catagory1;
        cat[1]=Catagory2;
        cat[2]=Catagory3;
        this.Catagory=cat;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public double getScore() {
        return Score;
    }

    public String getPrice() {
        return Price;
    }

    public String getZipCode() {
        return ZipCode;
    }

    public void setId(int id) {
        Id = id;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setScore(int score) {
        Score = score;
    }

    public void setPrice(String price) {
        Price = price;
    }

    public void setZipCode(String zipCode) {
        ZipCode = zipCode;
    }
    void addFood(FoodObjects food){
        Foodlist.add(food);
    }

    public String[] getCatagory() {
        return Catagory;
    }
    boolean machedCatagory(String Catagory){
        for(int i=0;i<3;i++){
            if(this.Catagory[i].equals(Catagory)) return true;
        }
        return false;
    }
}

