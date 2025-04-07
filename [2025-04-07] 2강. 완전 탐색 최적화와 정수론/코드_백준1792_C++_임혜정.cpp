#include <iostream>

using namespace std;

// 최대공약수 계산
int Calc(int x, int y) {
    while (y != 0) {
        int num = y;
        y = x % y;
        x = num;
    }
    return x;
}

int main() {
    int n;
    cin >> n;

    int* results = new int[n];  // 결과를 저장할 배열

   
    for (int i = 0; i < n; i++) {
        int a, b, c;
        cin >> a >> b >> c;

        int count = 0;

        for (int j = 1; j <= a / c; j++) {
            for (int r = 1; r <= b / c; r++) {
                // j와 r이 서로소일 때
                if (Calc(j, r) == 1) {
                    count++;
                }
            }
        }

        results[i] = count;  // 결과 배열에 저장
    }


    for (int i = 0; i < n; i++) {
        cout << results[i] << endl;
    }

    delete[] results;
    return 0;
}
