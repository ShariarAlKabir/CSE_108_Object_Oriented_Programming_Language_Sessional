public class FoodObjects{
//    int maxresturantsize=5;
    int ResturantId;
    String Catagory;
    String Name;
    double Price;
    FoodObjects(int ResturantId,String Catagory,String Name,double Price){
        this.ResturantId=ResturantId;
        this.Catagory=Catagory;
        this.Name=Name;
        this.Price=Price;
    }

    public int getResturantId() {
        return ResturantId;
    }

    public String getCatagory() {
        return Catagory;
    }

    public String getName() {
        return Name;
    }

    public double getPrice() {
        return Price;
    }

    public void setResturantId(int resturantId) {
        ResturantId = resturantId;
    }

    public void setCatagory(String catagory) {
        Catagory = catagory;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setPrice(int price) {
        Price = price;
    }
    void showFood(){
        System.out.println("Restaurant Id: "+ResturantId);
        System.out.println("Catagory: "+Catagory);
        System.out.println("Name: "+Name);
        System.out.println("Price: "+Price);
        System.out.println();
    }
}
