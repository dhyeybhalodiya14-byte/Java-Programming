#include<stdio.h>
int main(){
    int n;
    printf("enter size of array:-");
    scanf("%d",&n);
    int a[n];
    for (int i = 0; i < n; i++)
    {
        printf("enter element number :-");
        scanf("%d",&a[i]);
    }
    int sum=0;
    for (int i = 0; i < n; i++)
    {
        if (a[i]%2==0)
        {
            sum = sum + a[i];
        }
        
    }
    printf("Sum of all even elements is = %d",sum);
    
    
}