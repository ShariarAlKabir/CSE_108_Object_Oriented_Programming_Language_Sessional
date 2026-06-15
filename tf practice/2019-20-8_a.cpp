#include<iostream>
using namespace std;
class fraction{
    int x,y;
    public:
    fraction(int x=0,int y=1){
        this->x=x;
        this->y=y;
    }
    int getx(){
        return x;
    }
    int gety(){
        return y;
    }
    fraction operator++(){
        this->x++;
        this->y++;
        return *this;

    }
};
int main(){
    fraction f(10,20);
    ++f;
    cout<<f.getx()<<"/"<<f.gety()<<endl;
    return 0;
}