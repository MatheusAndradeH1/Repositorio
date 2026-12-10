#include <stdio.h>
#include <stdlib.h>
#include <string.h>

//Professores: Paulo e Marli
//Disciplina SI220


void calcCaminhosPassaAqui(int m,int n,int l,int c ,double dp[m][n]) {
  
     for (int i =0; i <= l; i++) {
        dp[i][0] = 1;
    }
    for (int j = 0; j <= c; j++) {
        dp[0][j] = 1;
    }

    // Preenchimento da matriz dp com os valores de caminhos poss�veis
    for (int i = 1; i <= l; i++) {
        for (int j = 1; j <= c; j++) {
            dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
        }
    }

   
    // Inicialize as c�lulas iniciais com valor da celula que deve -se passar
    for (int i = l + 1; i < m; i++) {
        dp[i][c] = dp[l][c];  
    }
    for (int j = c + 1; j < n; j++) {
        dp[l][j] = dp[l][c];  
    }

    // Preenchimento da matriz dp com os valores de caminhos poss�veis
    for (int i = l + 1; i < m; i++) {
        for (int j = c + 1; j < n; j++) {
            dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
        }
    }

for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
           if(i>l&&j<c|| i<l&&j>c){
            printf("%s\t"," ");
           }
            else
                {
                   printf("%.0f\t", dp[i][j]);

                 }
        }
        printf("\n");
    }
 



}



int main(int numargs,char* arg[]) {
int m,n,l,c;
if (numargs == 2 || numargs == 4  ) {
      printf ("Numero de argumentos errado.\n");
      return EXIT_FAILURE;
   }
if(numargs==1){
 printf("\n");
printf("%s","O primeiro argumento #linhas,\no segundo argumento #colunas,\no terceiro e quarto argumentos:\nlinha e coluna da celula que se deve passar obrigatoriamente.\n");
printf("%s","Exemplo usando uma matriz 10x10 passando pela celula 2,3\n");
printf("%s","./Atv01D 10 10 2 3\n");
printf("%s","Exemplo numero de caminhos em uma matriz 10x10 \n");
printf("%s","./Atv01D 10 10 \n ou ./Atv01D 10 10 0 0 \n ");
printf("\n");

return 0;}

m = strtol (arg[1], NULL, 10);
n = strtol (arg[2], NULL, 10);

if(m<0 || n<0){return 0;}

double dp[m][n];
if(numargs==3){
l=0;
c=0;
calcCaminhosPassaAqui(m,n,l,c,dp);
return 0;
}
if(numargs==5){
l = strtol (arg[3], NULL, 10);
c = strtol (arg[4], NULL, 10);
if(l<0 || c<0){return 0;}
calcCaminhosPassaAqui(m,n,l,c,dp);
return 0;
}
    return 0;
}
