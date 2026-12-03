//doubling search or exponential search -> jab bhi infinite size sorted array ho tab lagani h
//exact space bata deta h jaha binary search lagani h

if(arr.get(0)==target){
  return 0;
}
int  i = 1;
while(arr.get(0)<=target){
  i = i*2;
}
if(arr.get(i)>target){
  int s = i/2;
  int e = i;
  while(s<=e){
    int mid = s+(e-s)/2;
    if(arr.get(mid)==target){
      return mid;
    }
    if(arr.get(mid)>target){
      e = mid-1;
    }
    else{
      s = mid+1;
    }
  }
}
else{
  return -1;
}
  
