H, W= map(int, input().split()) #전체 2차원 세계길이 h,w
block=list(map(int, input().split())) # 블럭 높이가 담긴 리스트

maxindex=block.index(max(block)) #최댓값 가진 리스트의 인덱스 출력 - for문 나누기 

water = 0
left_max=0 #지금만난 벽 중 제일 높은 벽벽
#blockindex중 가장 큰 블럭값을 가진 인덱스 기준으로 왼쪽부터 maxindex for문
for i in range(maxindex):
    left_max = max(left_max,block[i])
    water+=left_max- block[i] #그 칸에 고일 수 있는 물의 양양
    
right_max=0
#오른쪽인덱스부터 maxindex까지의 for문
for i in range(W-1,maxindex,-1):
    right_max=max(right_max,block[i])
    water+=right_max-block[i]

print(water)

