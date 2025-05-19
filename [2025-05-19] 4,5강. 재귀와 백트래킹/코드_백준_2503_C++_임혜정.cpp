#include <iostream>
using namespace std;

// 디지털미디어학과, 2024111470, 임혜정

int guesses[100], strikes[100], balls[100];
int N;
int score = 0; // 가능한 답의 총 개수
bool visited[10]; // 1~9 사용 여부

void StrikeBall(int answer, int guess, int& strike, int& ball) {
    strike = 0;
    ball = 0;

    int Answer[3];
    int Guess[3];

    Answer[0] = answer / 100;
    Answer[1] = (answer / 10) % 10;
    Answer[2] = answer % 10;

    Guess[0] = guess / 100;
    Guess[1] = (guess / 10) % 10;
    Guess[2] = guess % 10;

    for (int i = 0; i < 3; i++) {
        if (Answer[i] == Guess[i])
            strike++;
    }

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (i != j && Answer[i] == Guess[j])
                ball++;
        }
    }
}


void generate(int depth, int num) {
    if (depth == 3) {
        int a = num / 100;
        int b = (num / 10) % 10;
        int c = num % 10;

        // 0 포함되면 제외
        if (a == 0 || b == 0 || c == 0) return;

        bool valid = true;

        for (int j = 0; j < N; j++) {
            int guess = guesses[j];
            int expectedS = strikes[j];
            int expectedB = balls[j];

            int strike = 0, ball = 0;
            StrikeBall(num, guess, strike, ball);

            if (strike != expectedS || ball != expectedB) {
                valid = false;
                break;
            }
        }

        if (valid) score++;
        return;
    }

    for (int i = 1; i <= 9; i++) {
            generate(depth + 1, num * 10 + i);
    }
}

int main() {
    cin >> N;

    for (int i = 0; i < N; i++) {
        cin >> guesses[i] >> strikes[i] >> balls[i];
    }

    generate(0, 0); // 재귀 시작

    cout << score << endl;
    return 0;
}
