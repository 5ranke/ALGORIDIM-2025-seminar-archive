// 백준 2748: 피보나치의 수2
// 계속 틀렸다고 해서 뭐가 틀렸나 했더니 자료형을 int를 써서.. 

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());

		if (n == 0)
			System.out.print(0);
		else if (n == 1)
			System.out.print(1);
		else {
			long a = 0;
			long b = 1;
			for (int i = 1; i < n; i++) {
				long result = a + b;
				a = b;
				b = result;
			}
			System.out.print(b);
		}
	}
}
