class constructorOL {
    public constructorOL()
    {
        System.out.println("DHARMALA SHIVA");
    }
    public constructorOL(int x)
    {
        System.out.println("ADD="+(x+x));
    }
    public constructorOL(int x,float y)
    {
        System.out.println("MUL="+(x*y));
    }
    public constructorOL(int x,float y,int z)
    {
        System.out.println("AVERAGE="+((x+y+z)/3));
    }

    public static void main(String a[])
    {
        constructorOL c=new constructorOL();
        constructorOL c1=new constructorOL(4);
        constructorOL c2=new constructorOL(4,4.44f);
        constructorOL c3=new constructorOL(2,3.33f,4);
    }
}
