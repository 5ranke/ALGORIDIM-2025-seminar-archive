import sys
sys.setrecursionlimit(10**6) #recursion error 방지

def recur(y, x):
    # 목적지에 도달한 경우 경로 1개로 카운트
    if y == Y - 1 and x == X - 1: #크기에 해당하는 값에서 하나씩 빼주면 좌표
        return 1

    # 이미 계산된 경로 수가 있으면 재사용
    if dp[y][x] != -1:
        return dp[y][x]

    route = 0  # 현재 위치에서 도착지까지 가능한 경로 수

    # 상, 하, 좌, 우 네 방향 탐색
    for dy, dx in [[1, 0], [-1, 0], [0, 1], [0, -1]]:
        ey = y + dy  # 다음 y 위치
        ex = x + dx  # 다음 x 위치

        # 좌표가 유효한 범위 안에 있는지 확인
        if 0 <= ey < Y and 0 <= ex < X:
            # 내리막길(현재 위치보다 낮은 위치)인 경우에만 이동
            if graph[y][x] > graph[ey][ex]:
                route += recur(ey, ex)  

    dp[y][x] = route  # 계산된 경로 수 저장 
    return dp[y][x]

#-------------------------------------------------------
# 입력 받기
Y, X = map(int, input().split())  # 세로(Y), 가로(X) 크기 입력
graph = [list(map(int, input().split())) for _ in range(Y)]  # 높이 정보
dp = [[-1 for _ in range(X)] for _ in range(Y)]  #-1: 아직 계산 안 됨

# (0, 0)에서 시작하여 도착점까지의 내리막 경로 수 계산
answer = recur(0, 0)

print(answer)
