age = 20

# if-else
if age >= 18:
    print("Eligible to vote")
else:
    print("Not eligible")

# if-elif-else
marks = 85

if marks >= 90:
    print("Grade A")
elif marks >= 75:
    print("Grade B")
else:
    print("Grade C")

# for loop
for i in range(5):
    print("For loop:", i)

# while loop
count = 0
while count < 3:
    print("While loop:", count)
    count += 1

# break and continue
for i in range(5):
    if i == 2:
        continue
    if i == 4:
        break
    print("Value:", i)

# loop with else
for i in range(3):
    print(i)
else:
    print("Loop finished")
