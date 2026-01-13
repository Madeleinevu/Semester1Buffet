import requests  
num = int(input("How many jokes do you want? "))

for i in range(num):
    joke = requests.get("https://v2.jokeapi.dev/joke/Any?type=twopart").json()
    print()
    print("Joke", i + 1)
    print(joke["setup"])
    print(joke["delivery"])