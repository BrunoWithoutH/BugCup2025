#include <stdio.h>
#include <math.h> // Necessário para a função sqrt()

int main() {
    float a, b, c;
    int delta, x1, x2; 

    // 1. Solicita os coeficientes ao usuário
    printf("Calculo da Equacao de Bhaskara\n");
    printf("Digite o valor de A: ");
    scanf("%f", &a);
    printf("Digite o valor de B: ");
    scanf("%f", &b);
    printf("Digite o valor de C: ");
    scanf("%f", &c);

    // 2. Calcula o delta
    delta = (b * b) - 4 * a * c; 
    
    // 3. Verifica as condições do delta e calcula as raízes
    if (a == 0) {
        printf("Erro: O coeficiente 'a' não pode ser zero.\n");
    } else if (delta < 0) {
        printf("A equação não possui raízes reais (Delta = %.2f).\n", (float)delta);
    } else if (delta == 0) {
        x1 = -b / (2 * a);
        printf("A equação possui uma raiz real e ela é: X = %.2f\n", (float)x1);
    } else { // delta > 0
        x1 = (-b + sqrt(delta)) / (2 * a);
        x2 = (-b - sqrt(delta)) / (2 * a);
        printf("A equação possui duas raízes reais:\n");
        printf("X1 = %.2f\n", (float)x1);
        printf("X2 = %.2f\n", (float)x2);
    }

    return 0;
}