#quick sort

#choose a pivot element
#the choosing element should be a standard method
#either 1st or last element
#place the element in its right place lets say that as pos 
#then the array breaks into two parts such that 0 to pos-1 and pos+1 to n-1


def qs(arr,start,end):
    if start>=end:
        return
    pi=end
    lf=start
    sf=end-1

    while lf<=sf:
        while (lf<=sf )and arr[lf]<=arr[pi]:
            lf+=1
        while lf<=sf and arr[sf]>arr[pi]:
            sf-=1
        if lf<sf:
            arr[lf],arr[sf] = arr[sf],arr[lf]
    arr[pi],arr[lf]=arr[lf],arr[pi]

    left=qs(arr,start,lf-1)
    right=qs(arr,lf+1,end)


arr=[3,2,5,6,1,7,8,4]
qs(arr,0,len(arr)-1)
print(arr)
