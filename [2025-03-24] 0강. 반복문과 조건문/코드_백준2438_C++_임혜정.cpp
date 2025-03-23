#include <iostream>
using namespace std;

int main() {
    int N;
    cin >> N;  //N 값 입력

    for (int i = 1; i <= N; i++) {  //반복
        for (int j = 1; j <= i; j++) {  //별 출력
            cout << "*";
        }
        cout << endl;
    }

    return 0;
}