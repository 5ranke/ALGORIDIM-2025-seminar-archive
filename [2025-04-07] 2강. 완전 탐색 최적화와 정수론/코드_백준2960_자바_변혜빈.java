import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());

		boolean[] array = new boolean[n + 1]; // 인덱스로

		int cnt = 0;
		// 에라토스테네스의 체
		for (int i = 2; i <= n; i++) {
			// i가 소수일 때
			if (!array[i]) {
				for (int j = i; j <= n; j += i) {
					if (!array[j]) {
						array[j] = true;
						cnt++;
						if (cnt == k) {
							System.out.print(j);
							return;
						}
					}
				}
			}
		}
	}
}