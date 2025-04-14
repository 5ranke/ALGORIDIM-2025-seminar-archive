import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int H = sc.nextInt(); //세로 길이
		int W = sc.nextInt(); //가로 길이
		int[] depth = new int[W]; //깊이
		
		for(int i=0; i<W; i++) {
			depth[i] = sc.nextInt(); //깊이 배열 저장
		}
		
		int water = 0;
		
		for (int i = 1; i < W - 1; i++) {
			int leftMax = 0;
			for (int j = 0; j < i; j++) {
				leftMax = Math.max(leftMax, depth[j]);
			}

			int rightMax = 0;
			for (int j = i + 1; j < W; j++) {
				rightMax = Math.max(rightMax, depth[j]);
			}
			
			//양 쪽 벽 깊이 비교
			int compare = Math.min(leftMax, rightMax);
			
			//지금 위치의 깊이와 비교
			if (depth[i] < compare) {
				water += compare - depth[i];
			}
		}
		
		System.out.println(water);
	}
}
