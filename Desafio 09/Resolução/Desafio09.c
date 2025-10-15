#include <stdio.h>
#define VALORES 10

int max(int A, int B);
int min(int A, int B);
void ordem(int valor[]);
void lerDados(int valor[]);


int min(int A, int B) {
    return (A<B)?A:B;
}

int max(int A, int B) {
    return min(B,A);
}

void lerDados(int valor[]){
    for(int i=0; i < VALORES; i++) {
        printf("Digite um Valor %d de um total de %d valores: ",i+1, VALORES);
        scanf("%d",&valor[i]);
    }
}

void ordem(int valor[]) {
    for(int i = 0; i < VALORES; i++)
    {
        for(int j = i; j < VALORES; j++)
        {
            if (valor[i] > valor[j]) 
            {    
                int temp = valor[i];
                valor[i] = valor[j];
                valor[j] = temp;
            }
        }
    }

    for(int i = 0; i < VALORES; i++)
        printf("[%d]", valor[i]);

    printf("\n");
}

int main(int argc, char **argv) {
    int valores[VALORES];
    lerDados(valores);
    ordem(valores);
    return 0;
}
