#include <iostream>
using namespace std;

int main() {
    int A[51];  // 배열 A에 숫자 저장함 (최대 50개)
    int N = 0;

    // 입력이 끝날 때까지 숫자 받음
    while (cin >> A[N]) {
        N++; // 받은 숫자 개수 증가함
    }

    // 숫자 오름차순으로 정렬
    for (int i = 0; i < N - 1; i++) {
        for (int j = i + 1; j < N; j++) {
            if (A[j] < A[i]) {
                int temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }
    }

    int total = 0; // 최종적으로 추가해야 할 숫자의 총 개수 저장 -> total 변수
    for (int i = 0; i < N - 1; i++) {
        int a = A[i];
        int b = A[i + 1];

        int x = a;  // 최대공약수 구하기
        int y = b;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        int g = x;

        if (g != 1) { // 최대공약수가 1이 아니면 b-a만큼 차이 o
            int gap = b - a;
            total += gap / g - 1; // = 추가해야 할 수의 개수
        }
    }

    cout << total << endl;  // 최종적으로 추가해야 하는 숫자의 개수 출력함
    return 0;
}
