#include<iostream>
using namespace std;
class complex{
    int real,imag;
    public:
    complex(int a=0,int b=0){
        real = a;
        imag = b;
    }
    friend istream &operator>>(istream &stream, complex &object);
    friend ostream &operator<<(ostream &stream, complex &object);
};
istream &operator>>(istream &stream, complex &object){
    stream>>object.real>>object.imag;
    return stream;
}
ostream &operator<<(ostream &stream,complex &object){
    stream<<object.real<<" + "<<object.imag<<"i"<<endl;
    return stream;
}
int main(){
    complex kabir;
    cin>>kabir;
    cout<<kabir;
    return 0;
}
