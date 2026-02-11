public class Body {
    public static final double G = 6.67*Math.pow(10,-11);
    
    public static final double earth = 5.9720*Math.pow(10,24);
    public static final double mars = 6.4191*Math.pow(10,23);
    public static final double neptune = 1.0244*Math.pow(10,26);


    private double posx,posy,velx,vely,ax,ay,F_Tx,F_Ty,m;
    private String name;

    public Body(String _name, double mass) {
        name = _name;
        m = mass;

        posx = Math.random() * 1000000;
        posy = Math.random() * 1000000;
        velx = Math.random() * 1000;
        vely = Math.random() * 1000;
        ax = 0;
        ay = 0;
        F_Tx = 0;
        F_Ty = 0;
    }

    public void update() {
        ax = F_Tx/m;
        ay = F_Ty/m;
        velx += ax;
        vely += ay;
        posx += velx;
        posy += vely;
    }

    public void addForceByBody(Body b) {
        F_Tx += G*m*b.m/(Math.pow((posx-b.posx),2));
        F_Ty += G*m*b.m/(Math.pow((posy-b.posy),2));
    }
}