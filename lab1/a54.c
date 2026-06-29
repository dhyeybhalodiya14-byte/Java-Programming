#include<stdio.h>
int main(){
    int n;
    printf("enter n:-");
    scanf("%d",&n);
    char a[n];
    for (int i = 0; i <= n; i++)
    {
        scanf("%c",&a[i]);
    }
    for (int i = 1; i <= 7; i++)
    {
        for (int k = 1; k <= n-i; k++)
        {
            printf(" ");
        }
        
        
        for (int j = 1; j <= i; j++)
        {
            printf("%c ",a[j]);
            
            
        }
        printf("\n");
    }
    
}