import random

amount = int(input("How many random numbers would you like :3 ? "))

numbers = []
for i in range(amount):
    numbers.append(random.randint(1, 10))

print("Your numbers are: ", end="")
for i in range(amount):
    if i == amount - 1: 
        print(numbers[i])
    else:
        print(numbers[i], end=", ")