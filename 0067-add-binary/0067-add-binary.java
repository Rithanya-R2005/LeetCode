class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb=new StringBuilder();
        int i=a.length()-1;
        int j=b.length()-1;
        int carry=0;
        while(i>=0 && j>=0){
            if(a.charAt(i)=='1' && b.charAt(j)=='1'){
                if(carry==0){
                    sb.append("0");
                    carry=1;
                }
                else{
                    sb.append("1");
                    carry=1;
                }
                i--;
                j--;
            }
            else if((a.charAt(i)=='0' && b.charAt(j)=='1') || (a.charAt(i)=='1' && b.charAt(j)=='0')){
                if(carry==0){
                    sb.append("1");
                }
                else{
                    sb.append("0");
                    carry=1;
                }
                i--;
                j--;
            }
            else{
                if(carry==0){
                    sb.append("0");
                }
                else{
                    sb.append("1");
                    carry=0;
                }
                i--;
                j--;
            }
        }
        while(i>=0){
            if(carry==1 && a.charAt(i)=='1'){
                sb.append("0");
            }
            else if(carry==1 && a.charAt(i)=='0'){
                sb.append("1");
                carry=0;
            }
            else if(carry==0 && a.charAt(i)=='1'){
                sb.append("1");
            }
            else if(carry==0 && a.charAt(i)=='0'){
                sb.append("0");
            }
            i--;
        }
        while(j>=0){
            if(carry==1 && b.charAt(j)=='1'){
                sb.append("0");
            }
            else if(carry==1 && b.charAt(j)=='0'){
                sb.append("1");
                carry=0;
            }
            else if(carry==0 && b.charAt(j)=='1'){
                sb.append("1");
            }
            else if(carry==0 && b.charAt(j)=='0'){
                sb.append("0");
            }
            j--;
        }
        if(carry==1){
            sb.append("1");
        }
        sb=sb.reverse();
        return sb.toString();
    }
}