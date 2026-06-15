#include<iostream>
using namespace std;
class f{
    public:
    int x;
    f(int x=0){
        this->x=x;
        cout<<"Constructor called"<<endl;
    }
    f(const f& obj){
        x=obj.x+1;
        cout<<"Copy constructor called"<<endl;
    }
};
f update(f obj){
    // cout<<obj.x<<endl;
    cout<<"Update called"<<endl;
    f obj2=obj;
    //cout<<"Update called"<<endl;
    return obj2;
}
int main(){
    f obj1(1);
    f obj3=update(obj1);
    cout<<obj1.x<<" "<<obj3.x<<endl;
    return 0;
}