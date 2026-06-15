#include<iostream>
#include<iomanip>
using namespace std;
ostream &setup(ostream &stream){
    stream.width(10);
    stream.precision(6);
    stream.fill('%');
    stream.setf(ios::left);
    return stream;
}
int main(){
    cout<<setup<<123.45678<<endl;
    return 0;
}