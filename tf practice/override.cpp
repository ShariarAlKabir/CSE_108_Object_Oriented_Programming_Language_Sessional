#include<iostream>
using namespace std;
class base{
    public:
    virtual void print(){
        cout<<"base"<<endl;
    }
};
class derived:public base{
    public:
    void print(){
        cout<<"derived"<<endl;
    }
};
class derived2:public derived{
    public:
    void print(){
        cout<<"derived2"<<endl;
    }
};
int main(){
    base *b,x;
    derived d;
    derived2 d2;
    int n;
    while(true){
        cin>>n;
    if(n==3) b=&d;
    else if(n==2) b=&d2;
    else if(n==1) b=&x;
    b->print();
    }
    return 0;
}