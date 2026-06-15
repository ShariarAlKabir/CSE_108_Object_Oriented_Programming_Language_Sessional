#include<iostream>
using namespace std;
class vector{
    int x,y,z;
    string description;
    public:
    vector(int x=0,int y=0,int z=0, string description=""){
        this->x=x;
        this->y=y;
        this->z=z;
        
        this->description=description;
    }
    vector& operator=(vector obj){
        x=obj.x;
        y=obj.y;
        z=obj.z;
        description=obj.description;
        return *this;
    }
    vector operator+( vector obj){
        vector temp;
        temp.x=x+obj.x;
        // cout<<x<<" "<<obj.x<<endl;
        temp.y=y+obj.y;
        temp.z=z+obj.z;
        temp.description=description+" "+obj.description;
        // temp.show();
        return temp;
    }

    vector operator+=(vector obj){
        x+=obj.x;
        y+=obj.y;
        z+=obj.z;
        description=description+" "+obj.description;
        return *this;
    }

    vector operator+(double value){
        vector temp;
        temp.x=x+value;
        temp.y=y+value;
        temp.z=z+value;
        temp.description=description;
        return temp;
    }

    friend vector operator+(double value,vector obj){
        vector temp;
        temp.x=obj.x+value;
        temp.y=obj.y+value;
        temp.z=obj.z+value;
        temp.description=obj.description;
        return temp;

    }

    void show(){
        cout<<x<<"i "<<y<<"j "<<z<<"k\t"<<description<<endl;
    }
};

int main(){
    vector a(1,2,3,"a"),b(4,5,6,"b"),c;
    a.show();
    b.show();
    c=a+b;
    a=c+=b;
    a.show();
    c=b=a;
    a.show();
    b.show();
    c=100+b+a;
    c.show();
    return 0;
}