import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 백준 1520번: 내리막 길 (2차원 DP)
// 입력 1: M,N
// 입력 2 ~ M+1: N개의 숫자 (각 좌표의 가치값)
// 출력: (0,0) -> (M,N) 도달하는 경우의 수
// 조건: 상하좌우 선택지 중 가치가 현재보다 더 작은 곳으로만 이동 가능

public class Main {
	// 재귀 함수에서 사용해야 하므로 전역 선언
	static int M, N;
	static int[][] graph; // 각 좌표의 가치값
	static int[][] dp; // 해당 좌표에서 가능한 경로의 수
	static int[][] dir = {
			{ 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }
	}; // 상하좌우 이동하는데 필요한 차이값 미리 저장 (for문에 쓰려고)

	public static void main(String[] args) throws Exception {
		// 입력
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		M = Integer.parseInt(st.nextToken());
		N = Integer.parseInt(st.nextToken());

		// 초기화
		graph = new int[M][N];
		dp = new int[M][N];

		// 그래프 배열 값 입력
		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < N; j++) {
				graph[i][j] = Integer.parseInt(st.nextToken());
				dp[i][j] = -1; // -1로 초기화 (미방문일 경우의 값)
			}
		}

		// 경로의 수 구하기
		int route = countRoute(0, 0);
		System.out.println(route);
	}

	// 현재 좌표부터 (M,N) 까지의 경로의 수를 구하는 재귀 함수
	static int countRoute(int m, int n) {
		// 기저조건: (M,N)에 도착했다면 경로 1개 추가
		if (m == M - 1 && n == N - 1)
			return 1;

		// 이전에 이미 경로의 수를 계산 했다면 다시 계산하지 X
		if (dp[m][n] != -1)
			return dp[m][n];

		// 현재 좌표에서 (M,N) 까지의 경로의 수를 누적해서 담는 변수
		int route = 0;

		// 상하좌우 탐색
		for (int i = 0; i < 4; i++) {
			// 상하좌우 어디 탐색할지 정하기
			int am = m + dir[i][0];
			int an = n + dir[i][1];

			// 조건 1: 그래프 범위를 벗어나면 안됨
			if (am >= 0 && am < M && an >= 0 && an < N) {
				// 조건 2: 현재 좌표보다 더 작은 가치로만 이동 가능
				if (graph[m][n] > graph[am][an]) {
					route += countRoute(am, an);
				}
			}
		}

		// 상하좌우 모두 탐색 후에 route 값을 dp테이블에 저장
		dp[m][n] = route;
		return dp[m][n];
	}
}
