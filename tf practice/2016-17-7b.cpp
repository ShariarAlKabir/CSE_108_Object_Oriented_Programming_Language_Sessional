#include<iostream>
using namespace std;
class point{
    int x,y;
    public:
    point(int a,int b){
        x = a;
        y = b;
        cout<<"Constructor called"<<endl;
    }
    void show(){
        cout<<"("<<x<<","<<y<<")"<<endl;
    }
    point(const point &p){
        x = p.x;
        y = p.y;
        cout<<"Copy constructor called"<<endl;
    }
};
int main(){
    point *t1,*t2;
    t1 = new point(1,2);
    t2 = new point(*t1);
    point t3=*t1;
    // point t4;
    // t4=t3;
    return 0;
}
