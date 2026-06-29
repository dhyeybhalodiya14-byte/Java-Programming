#include<stdio.h>
int main(){
    int n,sum=0;
    printf("enter number n:-");
    scanf("%d",&n);
    int count=n;
    while(n!=0)
   {
        count=n%10;
        sum=sum+count;
        n=n/10;
   }
   printf("%d",sum);
    
}