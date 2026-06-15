#include<iostream>
using namespace std;
class myclass{
    int x;
    public:
    myclass(int i=0){
        x = i;
    }
    void show(){
        cout<<x<<endl;
    }

};
int main(){
    myclass obj[5] = {1,2,3,4,5};
    for(myclass i:obj){
        i.show();
    }
    return 0;
}