#include<iostream>
using namespace std;
class frame;
class photo{
    int width,length;
    public:
    photo(int width=0,int length=0){
        this->width=width;
        this->length=length;
    }
    int getwidth(){
        return width;
    }
    int getlength(){
        return length;
    }
    // photo operator+(int value){
    //     photo temp;
    //     temp.width=width+value;
    //     temp.length=length+value;
    //     return temp;
    // }

    //friend frame operator=(frame f,photo obj);
    //// assignment operator cannot be overloaded via friend function
};
class frame{
    int width,length;
    public:
    frame(int width=0,int length=0){
        this->width=width;
        this->length=length;
    }
    int getwidth(){
        return width;
    }
    int getlength(){
        return length;
    }
    frame operator+(int value){
        frame temp;
        temp.width=width+value;
        temp.length=length+value;
        return temp;
    }
    // frame operator=(photo obj){
    //     width=obj.getwidth();
    //     length=obj.getlength();
    //     return *this;
    // }

    friend frame operator+(photo obj,int value);

};

frame operator+(photo obj,int value){
    frame temp;
    temp.width=obj.getwidth()+value;
    temp.length=obj.getlength()+value;
    return temp;
}

int main(){
    photo p(10,20);
    frame f;
    f=p+10;
    cout<<f.getwidth()<<" "<<f.getlength()<<endl;
    return 0;

}