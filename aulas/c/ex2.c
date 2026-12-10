//Matheus Ribeiro de Andrade RA 221534
//Yoon Sung Jang RA 213087
#include <stdio.h>
#include <string.h>

int main(){
    int i;
    char palavra1[20];
    char palavra2[20];
    int count1[26] = {0};
    int count2[26] = {0};

    printf("Digite duas palavras separadas por enter\n");
    scanf("%s", palavra1);
    scanf("%s", palavra2);

    if(strlen(palavra1) != strlen(palavra2)){
        printf("As palavras nao sao anagramas.\n");
    }else{
        for(i=0; palavra1[i] != '\0'; i++){
        count1[palavra1[i] - 97]++;
        }

        for(i=0; palavra2[i] != '\0'; i++){
        count2[palavra2[i] - 97]++;
        }

        int anagrama = 1;

        for(i=0; i<26; i++){
            if(count1[i] != count2[i]){
            anagrama = 0;
            break;
            }
        }
        
        if (anagrama) {
            printf("As palavras sao anagramas.\n");
        } else {
            printf("As palavras nao sao anagramas.\n");
        }
    }

    return 0;
}