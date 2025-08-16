#include<stdio.h>

void printArray(int*A,int n){
    for(int i=0;i<n;i++)
    {
        printf("%d ",A[i]);
    }
    print("\n");
}
void bubbleSort(int *A,int n){
    int temp;
    int isSorted=0;
    for(int i=0;i<n-1;i++)  //for number of pass
    {
        printf("Working on pass numer %d\n",i+1);
        isSorted=1;
        for(int j=0;j<n-1-i;j++)  //for comparison in each pass
        {
        if(A[j]>[j+1]){
            temp=A[j];
           A[j]=A[j+1];
           A[j+1]=temp;
           isSorted=0;
        }
        }
        if(isSorted);
        return;
    }
    {

    }
}

void bubbleSort(int *A,int n){
    int temp;
    for(int i=0;i<n-1;i++) //for number of pass
    {
for(int j=0;j<n-1-i;j++)
{
    if(A[j]>A[j+1])
    {
temp=A[j];
A[j]=A[j+1];
A[j+1]=temp;
    }
}
    }
}
int main(){
    int A[]={12,54,65,7,23,9};
    int A[]={1,2,3,4,5,6};
    int n=6;
    printArray(A,n);  //printing the array before sorting
    bubbleSort(A,n);    //function to sort the array
    printArray(A,n);    //printing the array before sorting
    return 0;

}