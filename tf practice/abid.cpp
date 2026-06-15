    #include<iostream>
    using namespace std;
    class a{
        public:
        int x;
        a(int x=0){
            this->x=x;
            cout<<"Constructor called"<<endl;
        }
        a (const a& obj){
            x=obj.x+1;
            cout<<"Copy constructor called"<<endl;
        }
    };
    a update(a obj){
        cout<<"Update called"<<endl;
        a obj2=obj;
        cout<<"Update called"<<endl;
        return obj2;
    }
    int main(){
        a obj1(1);
        a obj2=update(obj1);
        cout<<obj1.x<<" "<<obj2.x<<endl;
        return 0;
    }