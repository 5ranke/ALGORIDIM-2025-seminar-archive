from itertools import permutations
n = int(input())
info = [input().split() for _ in range(n)]

#
def count_answer(candidate, query_num):
    sk = 0
    bl = 0
    for i in range(3):
        if candidate[i] == query_num[i]: #자리도 같아? 스트라이크
            sk += 1
        elif candidate[i] in query_num: #숫자만 같아? 볼볼
            bl += 1
    return sk, bl


#함수 활용해서 코드 후보군 만들기
candidates = [''.join(p) for p in permutations('123456789', 3)]


answer = 0

def backtrack(idx):
    global answer
    if idx == len(candidates):
        return

    candidate = candidates[idx]
    for info_num, info_s, info_b in info:
        sk, bl = count_answer(candidate, info_num)
        #조건이 안맞으면 인덱스 하나 걍 넘어가기
        if sk != int(info_s) or bl != int(info_b):
            backtrack(idx + 1)
            return

    # 조건 다 맞으면 가능한 답으로 하나 추가하기
    answer += 1
    backtrack(idx + 1)

backtrack(0)
print(answer)
