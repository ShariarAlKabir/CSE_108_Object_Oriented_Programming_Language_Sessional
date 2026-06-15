#include<iostream>
using namespace std;
class rational{
    int num,den;
    public:
    rational(){
        num=0;
        den=1;
    }
    rational(int n,int d){
        num=n;
        den=d;
    }
    rational operator++(){
        num++;
        den++;
        return *this;
    }
    void show(){
        cout<<num<<"/"<<den<<endl;
    }
    friend rational operator+(rational,rational);
};
rational operator+(rational a,rational b){
    rational c;
    c.num=a.num*b.den+b.num*a.den;
    c.den=a.den*b.den;
    return c;
}

int main(){
    rational a(1,2),b(3,4),c;
    c=++a;
    c=a+b;
    c.show();
}