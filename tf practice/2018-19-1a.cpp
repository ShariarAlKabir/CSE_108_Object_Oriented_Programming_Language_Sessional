#include<iostream>
using namespace std;
class student{
    int id;
    static int count;
    // count=0;
    public:
    student(){
        id = ++count;
    }
    void show(){
        cout<<"id = "<<id<<endl;
    }
    int total(){
        return count;
    }
};
int student::count = 0;
int main(){
    student *s=new student[120];
    for(int i=0;i<s[0].total();i++){
        s[i].show();
    }
}