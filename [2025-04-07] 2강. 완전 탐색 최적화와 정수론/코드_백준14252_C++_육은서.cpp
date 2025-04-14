#include <iostream>
#include <algorithm>
using namespace std; 

int N=1;
int A[51];
int cnt=0;

int gcd(int a, int b){
    if(a == 0) return b;
    return gcd(b % a, a);
}



int main(){
    //첫번째 입력 
    cin>>N;
    //두번째 입력 
    for(int i=0;i<N;i++){
        cin>>A[i];
    }
 
    //정렬 
    sort(A,A+N);
    int res=0;

    //두개씩 묶는 조합 
    for(int i=0;i<N-1;i++){
        res=gcd(A[i],A[i+1]);
        //공약수가 1보다 크면  
        if(res>1){
            bool flag=0;
            for(int j=A[i]+1;j<A[i+1];j++){
                //들어갈 공약수 찾기 
                if(gcd(j,A[i])==1 && gcd(j,A[i+1])==1){
                    //양쪽 다 공약수 1을 만족하면 하나만 추가 
                    flag=1;
                    cnt++;
                    break;
                }
            }
            //위 for문에서 flag가 1이 되지 않으면 양쪽 다 공약수 1을 만족하는 하나의 수가 없다는 뜻이므로 2개 추가
            if(flag==0)
                cnt+=2;
        }
    }

    cout<<cnt;

    return 0;
}
