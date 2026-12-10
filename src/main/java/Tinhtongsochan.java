public class Tinhtongsochan {
    public int tinhtongsole(int a, int b){
        if(a<1||b>500||a>b){
            throw new IllegalArgumentException("so phai tu 1 den 500");
        }
        int tong=0;
        for(int i=a;i<=b;i++){
            if(i%2!=0){
                tong=tong+i;
            }
        }
        return tong;

    }
}
