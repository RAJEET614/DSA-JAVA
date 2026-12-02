public class StringToIntegerAtoi{
    public int myAtoi(String s) {
        int i=0,n=s.length();
while(i<n&&s.charAt(i)==' '){
    i++;
}
int sign=1;
if(i<n&&s.charAt(i)=='-'){
    sign=-1;
    i++;
}
else if(i<n&&s.charAt(i)=='+'){
    sign=1;
    i++;
}
long num=0;
long limit=(sign==1)?Integer.MAX_VALUE:2147483648L;
while(i<n){
    char ch=s.charAt(i);
    if(ch<'0'  || ch>'9'){
        break;
    }
    int digit=ch-'0';
    if(num>(limit-digit)/10){
        return(sign==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
    }
    num=num*10+digit;
    i++;

}
return (int)(num*sign);




     
        
    }
}