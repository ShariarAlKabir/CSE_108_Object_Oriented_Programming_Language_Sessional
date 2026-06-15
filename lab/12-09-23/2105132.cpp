#include<bits/stdc++.h>
using namespace std;
int min(int a,int b){
    if(a<b){
        return a;
    }
    else {
        return b;
    }
}
int main(){
    int n;
    cin>>n;
    int array[n];
    for(int i=0;i<n;i++){
        cin>>array[i];
    }
    
    int ammount;
    cin>>ammount;
    int remain;
    int count=0;
    // int dp[ammount][n];
    // for(int i=0;i<ammount;i++){
    //     remain=i;
    //     for(int j=n-1;j>=0;j--){
    //         dp[i][j]=remain/array[j];
    //         remain%=array[j];
    //     }
    // }
    // int res=0;
    // for(int i=0;i<n;i++){
    //     res+=
    // }
    int dp[ammount];
    for(int i=0;i<ammount;i++){
        dp[i]=-1;
    }
    dp[0]=0;
    dp[1]=1;
    for(int i=2;i<ammount;i++){
        dp[i]=min(1+dp[i-1],i-i/array[i]);
    }
    cout<<dp[ammount]<<endl;
    return 0;
}