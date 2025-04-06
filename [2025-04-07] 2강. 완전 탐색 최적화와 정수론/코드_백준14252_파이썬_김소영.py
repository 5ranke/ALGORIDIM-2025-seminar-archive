import sys
input = sys.stdin.readline

# 입력으로 정수의 개수 n 받기
n = int(input())

# 입력으로 n개의 정수를 공백으로 구분하여 받고, 이를 정수 리스트로 변환하여 nums 변수에 저장
nums = list(map(int,input().split()))

# nums 리스트를 오름차순으로 정렬
nums.sort()

# 최대공약수를 구하는 함수
def _gcd(a,b):
    while a%b != 0:
        # a를 b로 나눈 나머지를 임시 변수 tmp에 저장
        tmp = a%b
        # b의 값을 a에 할당
        a = b
        # tmp(이전 a를 b로 나눈 나머지)의 값을 b에 할당
        b = tmp
    return b

# 추가해야 하는 수의 개수를 저장할 변수를 초기화
cnt = 0

# 정렬된 nums 리스트에서 인접한 두 수들을 탐색하기 위한 반복문
for i in range(0,n-1):  
    # 만약 두 수가 최대공약수가 1이 아닌 경우
    if _gcd(nums[i], nums[i+1]) != 1:
        # 두 수 사이의 값을 탐색
        for j in range(nums[i]+1, nums[i+1]):
            flag = True
            # 현재 수와 j의 최대공약수가 1인지 확인
            if _gcd(nums[i], j) == 1:
                # j와 다음 수의 최대공약수가 1인지 확인
                if _gcd(j, nums[i+1]) == 1:
                    # 만약 j가 모두와 서로소라면, cnt를 1 증가
                    cnt += 1
                    flag = False 
                    break
        # 두 수 사이에 어떤 수와도 두 수가 동시에 서로소이지 못했다면
        if flag:
            # 두 수를 서로소로 만들기 위해서는 최소한 두 개의 수를 추가해야 하므로 cnt를 2 증가
            cnt += 2
            
# 추가해야 하는 수의 최소 개수를 출력
print(cnt)
