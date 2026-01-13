def add (x, y):
    sum = x + y
    return sum
    
def mult (x, y):
    prod = x*y
    return prod
    
def printList (lst):
    i = 1
    for item in lst:
        print(str(i) + "." + item,)
        i = i + 1
        
def sumList(lstNum):
    sum = 0
    for num in lstNum:
        sum = sum + num
    return sum

ans = add(5, 3)
print(ans)

christmasList = ["clothes", "makeup", "plushies", "jewelry"]

listOfNumbers = [67, 6, 7, 21 , 41, 3, 589 ]
print(sumList(listOfNumbers))
