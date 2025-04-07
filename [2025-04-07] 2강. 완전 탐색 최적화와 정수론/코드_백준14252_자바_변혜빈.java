import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int N = Integer.parseInt(br.readLine());

		// 입력된 수열 배열에 저장
		StringTokenizer st = new StringTokenizer(br.readLine(), " ");
		int[] arr = new int[N];
		for (int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}

		// 오름차순 정렬
		Arrays.sort(arr);

		int result = 0;
		outer: for (int i = 0; i < N - 1; i++) {
			if (gcd(arr[i], arr[i + 1]) == 1) {
				continue;
			}
			// 좌우 모두와 GCD가 1이 되는 값 찾기
			for (int j = arr[i] + 1; j < arr[i + 1]; j++) {
				// 존재한다면? -> 1개 추가
				if (gcd(arr[i], j) == 1 && gcd(j, arr[i + 1]) == 1) {
					result++;
					continue outer;
				}
			}
			// 존재하지 않는다면? -> 2개 추가
			result += 2;
		}
		System.out.print(result);
	}

	static int gcd(int a, int b) {
		int tmp;
		while (b != 0) { // b가 0이 될 때까지
			tmp = a % b;
			a = b;
			b = tmp;
		}
		return a;
	}
}