import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	static int n; // 힌트의 개수
	static int[][] hint; // number/ strike/ ball
	static int count = 0; // 정답 후보의 개수

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());
		hint = new int[n][3];

		// 힌트 넣기
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			hint[i][0] = Integer.parseInt(st.nextToken());
			hint[i][1] = Integer.parseInt(st.nextToken());
			hint[i][2] = Integer.parseInt(st.nextToken());
		}

		recur(0, 100);
		System.out.println(count);
	}

	public static void recur(int hintIndex, int number) {
		if (number == 1000)
			return;

		// 기저 조건: 힌트 조건 n개를 모두 만족
		if (hintIndex == n) {
			count++;
			recur(0, number + 1); // 다음 수 확인
			return;
		}

		// 경우 1. 현재 인덱스 힌트와 조건이 일치 + 하는지 확인 겸 checker에서 가능한 숫자인지 확인
		if (checker(hintIndex, number)) {
			recur(hintIndex + 1, number);
		} // 경우 2. 현재 인덱스 힌트와 조건이 일치하지 않아서 정답 후보가 아님 -> 다음 수 진행
		else {
			recur(0, number + 1);
		}
	}

	// 중복된 수는 없는지
	// strike, ball이 현재 힌트 1개와 일치하는지
	public static boolean checker(int idx, int number) {
		// 힌트 정보 추출
		int _number = hint[idx][0];
		int _strike = hint[idx][1];
		int _ball = hint[idx][2];

		// 자릿수 추출
		int _A = _number / 100;
		int _B = (_number / 10) % 10;
		int _C = _number % 10;

		int A = number / 100;
		int B = (number / 10) % 10;
		int C = number % 10;

		// 0이 포함되거나 중복된 숫자 X
		if (A == 0 || B == 0 || C == 0)
			return false;
		if (A == B || A == C || B == C)
			return false;

		int strike = 0;
		int ball = 0;

		// 정답 후보인지 (strike, ball 일치하는지) 확인
		if (A == _A)
			strike++;
		if (B == _B)
			strike++;
		if (C == _C)
			strike++;

		if (A == _B || A == _C)
			ball++;
		if (B == _A || B == _C)
			ball++;
		if (C == _A || C == _B)
			ball++;

		return (strike == _strike) && (ball == _ball);
	}
}
