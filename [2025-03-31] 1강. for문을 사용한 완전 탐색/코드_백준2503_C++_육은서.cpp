#include <string>
#include <cstring>
#include <iostream>
using namespace std; 

int TC=1;

int main(){
	cin>>TC;
	string A[100];
	int stri[100];
	int ball[100];

	int output=0;

    //입력 
	for(int t=0;t<TC;t++){
		cin>>A[t]>>stri[t]>>ball[t];
	}

    //완전탐색 
    //나중에 풀이 보니까 123~987로 줄임 
	for(int tmp=100;tmp<1000;tmp++){
		string B=to_string(tmp);
        bool h=1;

		//서로 다른 세 자리 수 
		if(B[0]==B[1]||B[0]==B[2]||B[1]==B[2])
			continue;
		//빼먹은 부분 -> 1~9까지의 
		if(B[0]=='0'||B[2]=='0'||B[1]=='0')
			continue;

        //입력값 체크 
        for(int i=0;i<TC;i++){
            int bstri=0;
            int bball=0;

            //strike
            if(A[i][0]==B[0]) bstri++;
            if(A[i][1]==B[1]) bstri++;
            if(A[i][2]==B[2]) bstri++;
            if(bstri!=stri[i]){ 
                h=0;
                break;
            }

            //ball 
			if(A[i][0]==B[1] || A[i][0]==B[2]) bball++;
            if(A[i][1]==B[0] || A[i][1]==B[2]) bball++;
            if(A[i][2]==B[0] || A[i][2]==B[1]) bball++;
            if(bball!=ball[i]){ 
                h=0;
                break;
            }
        }
		//break되지 않고 여기까지 온 거면 output++
        if(h==1) output++;
	}
	cout<<output<<endl;
	return 0;
}