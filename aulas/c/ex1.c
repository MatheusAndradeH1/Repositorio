//Matheus Ribeiro de Andrade RA 221534
//Yoon Sung Jang RA 213087
#include <stdio.h>
#include <string.h>

int main(){
    int i, quantas;

    printf("Quantas cidades voce visitou?\n");
    scanf("%d", &quantas);

    char cidade[quantas][81];
    float gasto[quantas];

    for (i=0; i < quantas; i++){
        getchar();
        printf("Qual cidade voce visitou?\n");
        scanf("%s", cidade[i]);

        printf("Quanto voce gastou nessa cidade?\n");
        scanf("%f", &gasto[i]);
    }

    float totalGasto = 0.0;
    int viagemMaisCara = 0;
    int viagemMaisBarata = 0;

    for (i = 1; i < quantas; i++) {
        if (gasto[i] > gasto[viagemMaisCara]) {
            viagemMaisCara = i;
        }
        if (gasto[i] < gasto[viagemMaisBarata]) {
            viagemMaisBarata = i;
        }
    }

    for (i = 0; i < quantas; i++) {
        totalGasto += gasto[i];
    }

    printf("Viagem mais cara: %s - %.2f\n", cidade[viagemMaisCara], gasto[viagemMaisCara]);
    printf("Viagem mais barata: %s - %.2f\n", cidade[viagemMaisBarata], gasto[viagemMaisBarata]);
    printf("Total gasto com as viagens: %.2f\n", totalGasto);

    return 0;
}
