length = int(input("Please enter line length: "))
direction = input("do you want a horizontal or vertical line? ").lower()
if direction == "horizontal":
    for i in range(length):
        print("*", end="") 
elif direction == "vertical":
    for i in range(length):
        print("*")
else:
    print("Invalid choice! Please enter 'horizontal' or 'vertical'.")