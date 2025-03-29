import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Main {
	public static class Hint {
		String number;
		int strike;
		int ball;

		public Hint(String number, int strike, int ball) {
			this.number = number;
			this.strike = strike;
			this.ball = ball;
		}
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		// 힌트 입력
		int n = Integer.parseInt(br.readLine()); // 질문 횟수
		ArrayList<Hint> hints = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine(), " ");
			hints.add(new Hint(st.nextToken(),
					Integer.parseInt(st.nextToken()),
					Integer.parseInt(st.nextToken())));
		}

		// 완전 탐색 -> 123부터 987까지 모두 탐색하기
		int answer = 0;
		outer: for (int i = 123; i <= 987; i++) {
			String str_num = String.valueOf(i);
			// 각 자리 수는 1~9 이므로 0이 포함되면 continue
			if (str_num.charAt(1) == '0' || str_num.charAt(2) == '0')
				continue;
			// 각 자리 수는 서로 달라야 함
			if (str_num.charAt(0) == str_num.charAt(1) ||
					str_num.charAt(1) == str_num.charAt(2) ||
					str_num.charAt(2) == str_num.charAt(0))
				continue;
			// 현재 숫자를 n개의 힌트와 비교
			for (int j = 0; j < n; j++) {
				if (!compareTo(str_num, hints.get(j)))
					continue outer;
			}
			// 현재 숫자가 루프를 잘 끝마쳤다면 답으로 예상되는 수로 카운팅
			answer++;
		}

		System.out.print(answer);
		// 리소스 정리
		br.close();
	}

	// 현재 비교중인 숫자와, 힌트로 입력받은 숫자 사이의 strike, ball을 계산 후
	// 함께 입력받은 strike, ball 값과 입력
	public static boolean compareTo(String number, Hint hint) {
		int strike = 0;
		int ball = 0;

		// 현재 숫자와 입력 받은 숫자 사이 strike와 ball 계산
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (number.charAt(i) == hint.number.charAt(j)) {
					if (i == j)
						strike++;
					else
						ball++;
				}
			}
		}

		if (strike == hint.strike && ball == hint.ball)
			return true;
		else
			return false;
	}
}
