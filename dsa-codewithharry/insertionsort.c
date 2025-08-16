/*
#include <stdio.h>

void printArray(int A[], int n) {
    for (int i = 0; i < n; i++) {
        printf("%d ", A[i]);
    }
    printf("\n");
}

void insertionSort(int A[], int n) {
    int key, j;
    for (int i = 1; i < n; i++) {
        key = A[i];
        j = i - 1;

        while (j >= 0 && A[j] > key) {
            A[j + 1] = A[j];
            j--;
        }
        A[j + 1] = key;
    }
}

int main() {
    int A[] = {12,54,65,7,23,9};
    int n=6;
    int n = sizeof(A) / sizeof(A[0]);

    printf("Original array: ");
    printArray(A, n);

    insertionSort(A, n);

    printf("Sorted array: ");
    printArray(A, n);

    return 0;
}

*/

#include <stdio.h> 
void printArray(int*  A, int n){
    for(int i=0;i<n;i++)
    {
        printf("%d ", A[i]);
    }
    printf("\n");
}
void insertionSort(int *A,int n){
    int key,j;
    //loop for passes
for(int i=1;i<=n-1;i++)
{
  //loop for each pass
  key=A[i];
  j=i-1;

  //loop for each pass
  while(j>=0 && A[j] >key){
    A[j+1]=A[j];
    j--;
  }
  A[j+1]=key;
}
}
int main(){
    int A[] = {12, 54, 65, 7, 23, 9};
    int n = 6;
    printf("Original array: ");
    printArray(A, n);

    insertionSort(A, n);

    printf("Sorted array: ");
    printArray(A, n);
    return 0;
}