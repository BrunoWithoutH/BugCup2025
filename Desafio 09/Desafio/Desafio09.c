#include <stdio.h>
#define VALORES 10

int max(int A, int B);
int min(int A, int B);
void ordem(int valor[]);
void lerDados(int valor[]);

int main(int argc, char **argv) {
    int valores[VALORES];
    lerDados(valores);
    ordem(valores);
    return 0;
}

int min(int A, int B) {
    return (A<B)?A:B;
}

int max(int A, int B) {
    return min(B,A);
}

void lerDados(int valor[]){
    for(int i=1; i < VALORES; i++) {
        printf("Digite um Valor %d de um total de %d valores: ",i, VALORES);
        scanf("%d",&valor[i]);
    }
}

void ordem(int valor[]) {
    for(int i = 0; i < VALORES; i++)
    {
        int limite = VALORES -i;
        for(int j = 0; j < limite; j++)
        {
            if (max(valor[j],valor[j + 1])) 
            {    
                int temp = valor[j];
                valor[j] = valor[j + 1];
                valor[j + 1] = temp;
            }
        }
    }

    for(int i = 0; i < VALORES; i++)
        printf("[%d]", valor[i]);

    printf("\n");
}
