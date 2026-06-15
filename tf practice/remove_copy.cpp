#include<bits/stdc++.h>
using namespace std;
int main(){
    char str[]="The STL is power programming.";
    vector<char> v,v2(30);
    int i;
    for(int i=0;i<strlen(str);i++){
        v.push_back(str[i]);
    }
    cout<<"Original contents of v:\n";
    for(i=0;i<v.size();i++){
        cout<<v[i];
    }
    cout<<endl;
    replace_copy(v.begin(),v.end(),v2.begin(),' ','_');
    cout<<"Contents of v2 after removing spaces:\n";
    for(i=0;i<v2.size();i++){
        cout<<v2[i];
    }
    cout<<endl;
    return 0;
}