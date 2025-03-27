#include <iostream>
using namespace std;

//디지털미디어학과, 2024111470, 임혜정
void StrikeBall(int answer, int guess, int& strike, int& ball) {
	strike = 0;
	ball = 0;

	int Answer[3];
	int Guess[3];

	//숫자 비교 -> 각각 분리
	Answer[0] = answer / 100;
	Answer[1] = (answer / 10) % 10;
	Answer[2] = answer % 10;

	Guess[0] = guess / 100;
	Guess[1] = (guess / 10) % 10;
	Guess[2] = guess % 10;


	//스트라이크 계산
	for (int i = 0; i < 3; i++) {
		if (Answer[i] == Guess[i])
			strike++;
	}

	//볼 계산
	for (int i = 0; i < 3; i++) {
		for (int j = 0; j < 3; j++) {
			if (i != j && Answer[i] == Guess[j])
				ball++;
		}
	}
}


int main() {
	int N; //질문 수
	cin >> N;
	int score = 0; //답의 총 개수

	int guesses[100], strikes[100], balls[100];

	//숫자, 스트라이크, 볼 입력
	for (int i = 0; i < N; i++) {
		cin >> guesses[i] >> strikes[i] >> balls[i];
	}

	//가능한 세 자리 수
	for (int i = 123; i <= 987; i++) {
		int a = i / 100;
		int b = (i / 10) % 10;
		int c = i % 10;

		//세 자리 수 필수 조건(1~9까지의 서로 다른 숫자)
		if (a == b || a == c || b == c || a == 0 || b == 0 || c == 0) {
			continue; // 0이 있는 경우 추가(수정)
		}

		bool valid = true;

		//입력받은 값 확인
		for (int j = 0; j < N; j++) {
			int guess = guesses[j];
			int expectedS = strikes[j];
			int expectedB = balls[j];

			//스트라이크, 볼 계산
			int strike = 0, ball = 0;
			StrikeBall(i, guess, strike, ball);
			// i = 예상 숫자, guess = 입력 숫자, strike, ball = 계산한 값

			//입력한 값과 계산한 값이 맞는지 확인
			if (strike != expectedS || ball != expectedB) {
				valid = false;
				break;
			}

		}

		//모든 조건 만족 -> +1
		if (valid) {
			score++;
		}
	}

	cout << score << endl;

	return 0;
}