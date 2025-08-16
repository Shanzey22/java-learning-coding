#include<stdio.h>
int linearSearch(int arr[],int size,element){
    for(int i=0;i<size;i++)
    {
        if(arr[i]==element){
            return i;
        }
    }

    return -1;
}

int binarySearch(int arr[],int size,int element){
    int low ,mid,high;
low=0;
high=size-1;
while(low<high)
{//keep searching
    mid=(low+high)/2;
    if(arr[mid]==element){
        return mid;
    }
    if(arr[mid]==element){
        return mid;
    }
    else{
        high=mid-1;
    }
}
return -1;

int main(){
    //unsorted array for linear search
    //int arr[]={1,3,5,56,4,3,23,56,34,34};
    int arr[]={1,3,5,56,4,3,23,5,4,567,34,45};
    int size=sizeof(arr)/sizeof(int);
    element=56;
    int searchIndex=linearSearch(arr,size,element);
    printf("The element %d was found at index %d \n",element,searchIndex);
    return 0;
}
}