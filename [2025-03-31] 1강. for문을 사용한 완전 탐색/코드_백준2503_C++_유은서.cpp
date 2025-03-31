#include <iostream>
using namespace std;

// 숫자 num를 입력받아 각 자릿수로 쪼개어 각 split에 저장함
bool splitnumber(int num, int split[]) {
    if (num < 100 || num > 999) return false; //  숫자가 정확히 세자릿수인지 확인함, 3자리가 아니면 false반환

    split[0] = num / 100;         // 백의 자리
    split[1] = (num / 10) % 10;   // 십의 자리
    split[2] = num % 10;          // 일의 자리
    return true; // = 정상적으로 변환 
}

// 두 숫자를 비교하여 스트라이크, 볼 개수를 계산함
void countStrikeBall(int answer[], int guess[], int& strike, int& ball) {
    strike = 0;
    ball = 0;
    bool usedanswer[3] = { false, false, false }; // usedanswer변수를 이용해 중복되는 ball 개수를 방지함
    // strike 개수 확인 (같은 숫자가 같은 자리에 있을 때 증가)
    for (int i = 0; i < 3; i++) {
        if (answer[i] == guess[i]) {
            strike++; // answer과 guess가 같으면 strike 개수 1씩 증가
            usedanswer[i] = true;
        }
    }

    // ball 개수 확인 (같은 숫자가 다른 위치에 있을 때 증가)
    for (int i = 0; i < 3; i++) {
        if (answer[i] == guess[i]) continue;

        for (int j = 0; j < 3; j++) {
            if (i != j && answer[i] == guess[j] && !usedanswer[i]) {
                ball++; // i와 j가 다르고  answer과 guess가 다를 때 ball 개수 1씩 증가
                usedanswer[i] = true;
                break; // 한번 카운트하면 중복으로 카운트 x
            }
        }
    }
}

int main() {
    int n;
    cin >> n; // 사용자가 n개의 숫자, 스트라이크, 볼 개수를 입력

    int questions[100][3]; // 민혁이가 질문한 세 자리 수를 저장
    int expectedStrike[100], expectedBall[100]; // 각 질문의 예상 strike, ball 개수 저장

    for (int i = 0; i < n; i++) {
        int number;
        cin >> number >> expectedStrike[i] >> expectedBall[i];

        // splitnumber()을 이용해 숫자를 배열로 변환하여 저장함 
        if (!splitnumber(number, questions[i])) {
            cout << "잘못된 입력: " << number << endl; // 유효하지 않으면 (세자리수가 아닐 때) 프로그램 종료
            return 1; // 프로그램을 종료함
        }
    }

    int count = 0; // 가능한 정답 개수

    // 가능한 모든 세 자리 수(1~9 서로 다른 숫자) 를 탐색함
    for (int num = 123; num <= 987; num++) {
        int candidate[3];
       if  (!splitnumber(num, candidate)) continue;

        // 각 자릿수가 서로 다른 숫자인지 확인함
        if (candidate[0] == candidate[1] || candidate[1] == candidate[2] || candidate[0] == candidate[2]) {
            continue; // 중복 숫자 있으면 포함 x
        }
        if (candidate[0] == 0 || candidate[1] == 0 || candidate[2] == 0) { // 0은 포함 x
            continue;
        }

        bool isValid = true;

        // 모든 입력된 질문과 비교해서 예상된 strike, ball 개수와 일치하는지 확인함
        for (int i = 0; i < n; i++) {
            int strike, ball;
            countStrikeBall(candidate, questions[i], strike, ball);

            // 민혁이가 예상한 값과 다르면 정답 후보에서 제외
            if (strike != expectedStrike[i] || ball != expectedBall[i]) {
                isValid = false;
                break;
            }
        }

        // 모든 질문을 통과한 경우, 가능한 정답 개수가 증가해 count ++ 한다.
        if (isValid) {
            count++;
        }
    }

    cout << count << endl; // 가능한 숫자의 개수 출력한다.
    return 0;
}