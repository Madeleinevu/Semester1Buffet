num1 = int(input("Please enter the first number: "))
num2 = int(input("Please enter the second number: "))
operator = input("Please enter an operator (+, -, *, /): ")
if operator == "+":
    result = num1 + num2
elif operator == "-":
    result = num1 - num2
elif operator == "*":
    result = num1 * num2
elif operator == "/":
    # prevent division by zero
    if num2 != 0:
        result = num1 / num2
    else:
        result = "error - can't divide by zero"
else:
    result = "an invalid operator!"

print("Result:", result)