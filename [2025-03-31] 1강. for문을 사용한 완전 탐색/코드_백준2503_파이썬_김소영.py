import itertools  # 순열 생성을 위한 itertools 라이브러리 import


"""
    영수의 숫자와 민혁이의 추측을 비교하여 스트라이크와 볼 개수를 계산하는 함수.

    Args:
        youngsu_num_str: 영수가 생각한 세 자리 숫자 (문자열).
        minhyuk_guess_str: 민혁이가 추측한 세 자리 숫자 (문자열).

    Returns:
        strikes, balls: 스트라이크 개수와 볼 개수.
"""
def calculate_strike_ball(youngsu_num_str, minhyuk_guess_str):
    strikes = 0
    balls = 0

    # 스트라이크 개수 계산: 같은 위치에 같은 숫자가 있으면 스트라이크
    for i in range(3):
        if youngsu_num_str[i] == minhyuk_guess_str[i]:
            strikes += 1
            
    # 볼 개수 계산: 다른 위치에 같은 숫자가 있으면 볼
    for i in range(3):
        for j in range(3):
            if i != j and minhyuk_guess_str[i] == youngsu_num_str[j]:
                balls += 1
                
    return strikes, balls



n = int(input())

# 민혁이의 질문과 영수의 답변을 저장할 리스트 초기화
guesses = []


# N번 동안 민혁이의 질문과 영수의 답변을 입력받아 리스트에 저장
for _ in range(n):
    guess_str, strikes, balls = input().split() 
    guesses.append((guess_str, int(strikes), int(balls)))
    

# 영수가 생각했을 가능성이 있는 모든 세 자리 숫자를 생성 (1부터 9까지 서로 다른 세 개의 숫자)
possible_youngsu_numbers = []
for perm in itertools.permutations('123456789', 3):
    possible_youngsu_numbers.append("".join(perm))  # 생성된 순열을 문자열로 변환하여 리스트에 추가


# 영수가 생각했을 가능성이 있는 답의 총 개수를 저장할 변수 초기화
count = 0


# 가능한 모든 영수의 숫자에 대해 민혁이의 모든 질문에 대한 답변과 일치하는지 확인
for youngsu_num_str in possible_youngsu_numbers:
    is_possible = True

    for guess, expected_strikes, expected_balls in guesses:        
        # 현재 영수의 숫자와 민혁이의 추측을 비교하여 실제 스트라이크와 볼 개수 계산
        actual_strikes, actual_balls = calculate_strike_ball(youngsu_num_str, guess)
        # 계산된 스트라이크 또는 볼 개수가 영수의 답변과 다르면 현재 영수의 숫자는 불가능한 답
        if actual_strikes != expected_strikes or actual_balls != expected_balls:
            is_possible = False  
            break
        
    # 모든 질문에 대한 답변이 일치하면 가능한 답의 개수 증가
    if is_possible:
        count += 1

print(count)
