#include<bits/stdc++.h>
using namespace std;
int main(){
    string str1("123456789");
    string str2("abcdefghij");
    cout<<"Initial strings:\n";
    cout<<"str1: "<<str1<<endl;
    cout<<"str2: "<<str2<<endl;
    str1.replace(2,4,str2);
    // str1.insert(6,str2);
    // cout<<"str1 after insertion: "<<str1<<endl;
    // // str1.erase(6,13);
    // cout<<"str1 after deletion: "<<str1<<endl;
    // int i=str1.rfind("85");
    // cout<<"str1 after finding 123: "<<str1<<endl;
    // cout<<i<<endl;
    // string str3;
    // str3.assign(str1,i,str1.size());
    // cout<<"str3 after assigning: "<<str3<<endl;
    cout<<"str1 after replacement: "<<str1<<endl;
    return 0;
}