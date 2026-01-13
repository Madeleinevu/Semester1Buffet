spongebob = input("Please type or paste your text here: ")
result = ""
count = 0
for char in spongebob:
    if count % 2 == 0:
        result += char.lower()
    else:
        result += char.upper()
    count += 1
print(result)