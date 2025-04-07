# N과 K를 입력받아 정수형으로 변환하여 저장
N, K = map(int, input().split())

# 소수가 아닌 수(합성수)를 찾은 개수를 저장하는 변수 초기화
tmp = 0

# 0부터 N까지의 숫자에 대한 소수 여부를 저장하는 리스트 생성
array = [True] * (N + 1)

# 2부터 N까지의 숫자 순회
for i in range(2, N + 1):
    
    # 현재 숫자 i의 배수들을 순회
    # i부터 시작하여 i씩 증가하며 N까지 반복
    for j in range(i, N + 1, i):
        
        # j가 소수라면
        if array[j] != False:
            # i의 배수이므로 소수가 아님을 표시
            sieve[j] = False
            
            # 소수가 아닌 수를 찾았으므로 카운터를 1 증가
            tmp += 1
            
            # 소수가 아닌 수의 개수가 K와 같다면,
            if tmp == K:
                # 현재 소수가 아닌 수(j)를 출력
                print(j)
