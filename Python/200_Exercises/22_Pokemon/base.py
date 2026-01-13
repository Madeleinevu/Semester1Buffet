import requests
pokemon_name = input("Pls enter a pokemon name por favor: ")
url = "https://pokeapi.co/api/v2/pokemon/" + pokemon_name
pokemon = requests.get(url).json()
print("Name:", pokemon["name"])
print("Height:", pokemon["height"])
print("Weight:", pokemon["weight"])