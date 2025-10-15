import sys

if len(sys.argv) > 1:
    tabuada = int(sys.argv[1]) 
    if(tabuada >= 1):
        print(f"Tabuada do {tabuada}:")
        for i in range(1, 11):
            resultado = tabuada * i
            print(f"{tabuada} x {i} = {resultado}")
    else:
        print("Tabuada não pode ter número negativo.")
else:
    print("Nenhum parâmetro foi informado.")