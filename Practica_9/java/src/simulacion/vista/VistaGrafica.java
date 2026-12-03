package simulacion.vista;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import javax.imageio.ImageIO;
import javax.swing.*;
import simulacion.modelo.GeneradorVariables.Muestra;

public final class VistaGrafica {
    private static final Color INK=new Color(28,47,67), GRID=new Color(223,230,236), GREEN=new Color(21,148,119), RED=new Color(190,61,61), BLUE=new Color(114,172,211);
    private static final int W=1300,H=560;
    private record Ejes(int x,int y,int w,int h,double ymax){
        int px(double v){return x+(int)Math.round(v*w);} int py(double v){return y+h-(int)Math.round(v/ymax*h);}
    }
    private static void texto(Graphics2D g,String s,int x,int y,boolean centro){g.drawString(s,centro?x-g.getFontMetrics().stringWidth(s)/2:x,y);}
    private static void ejes(Graphics2D g,Ejes e,String titulo,String xlabel,String ylabel){
        g.setFont(new Font("SansSerif",Font.BOLD,20));g.setColor(INK);texto(g,titulo,e.x+e.w/2,e.y-20,true);
        g.setFont(new Font("SansSerif",Font.PLAIN,14));
        for(int i=0;i<=5;i++){double v=i/5.0;int x=e.px(v),y=e.py(v*e.ymax);g.setColor(GRID);g.drawLine(x,e.y,x,e.y+e.h);g.drawLine(e.x,y,e.x+e.w,y);g.setColor(INK);texto(g,String.format(Locale.ROOT,"%.1f",v),x,e.y+e.h+20,true);String t=String.format(Locale.ROOT,"%.2f",v*e.ymax);g.drawString(t,e.x-9-g.getFontMetrics().stringWidth(t),y+5);}
        g.drawRect(e.x,e.y,e.w,e.h);texto(g,xlabel,e.x+e.w/2,e.y+e.h+42,true);
        var old=g.getTransform();g.rotate(-Math.PI/2,e.x-55,e.y+e.h/2);texto(g,ylabel,e.x-55,e.y+e.h/2,true);g.setTransform(old);
    }
    private static void curva(Graphics2D g,Ejes e,java.util.function.DoubleUnaryOperator f,Color c){Path2D p=new Path2D.Double();for(int i=0;i<=400;i++){double x=i/400.0;int px=e.px(x),py=e.py(f.applyAsDouble(x));if(i==0)p.moveTo(px,py);else p.lineTo(px,py);}g.setColor(c);g.setStroke(new BasicStroke(2.5f));g.draw(p);g.setStroke(new BasicStroke(1));}
    private static void leyenda(Graphics2D g,int x,int y,Color c,String s){g.setColor(c);g.fillRect(x,y-11,14,10);g.setColor(INK);g.drawString(s,x+20,y);}
    public static void graficar(Muestra m,Path ruta,boolean mostrar) throws IOException {
        BufferedImage img=new BufferedImage(W,H,BufferedImage.TYPE_INT_RGB);Graphics2D g=img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g.setColor(Color.WHITE);g.fillRect(0,0,W,H);
        int n=m.x().length,a=0;int[] bins=new int[20];for(int i=0;i<n;i++)if(m.aceptados()[i]){a++;bins[Math.min(19,(int)(20*m.x()[i]))]++;}
        double max=m.k();for(int b:bins)if(a>0)max=Math.max(max,20.0*b/a);max=Math.ceil(max*1.1*2)/2;
        g.setColor(INK);g.setFont(new Font("SansSerif",Font.BOLD,22));texto(g,String.format(Locale.ROOT,"k=%d | %s | N=%d | E=%.2f%% (teórica %.2f%%)",m.k(),m.propuesta(),n,100.0*a/n,100/m.m()),W/2,35,true);
        Ejes e=new Ejes(95,110,505,340,1), h=new Ejes(750,110,505,340,max);
        ejes(g,e,"Decisión de aceptación","Candidato X","Uniforme U");ejes(g,h,"Histograma y curva objetivo","Variable X","Densidad");
        for(int i=0;i<n;i++){g.setColor(m.aceptados()[i]?new Color(21,148,119,90):new Color(190,61,61,90));g.fillOval(e.px(m.x()[i])-2,e.py(m.u()[i])-2,4,4);}
        curva(g,e,m::umbral,INK);
        if(a>0)for(int i=0;i<20;i++){int x=h.px(i/20.0),right=h.px((i+1)/20.0),y=h.py(20.0*bins[i]/a);g.setColor(BLUE);g.fillRect(x+1,y,right-x-1,h.y+h.h-y);}
        curva(g,h,m::f,RED);
        g.setFont(new Font("SansSerif",Font.PLAIN,14));leyenda(g,95,525,GREEN,"Aceptados");leyenda(g,235,525,RED,"Rechazados");leyenda(g,390,525,INK,"f(x)/(M g(x))");leyenda(g,750,525,BLUE,"Muestra aceptada");leyenda(g,950,525,RED,"Densidad teórica f(x)");
        g.dispose();String nombre="k"+m.k()+"_"+m.propuesta()+"_"+n;
        ImageIO.write(img,"png",ruta.resolve(nombre+".png").toFile());
        if(mostrar)SwingUtilities.invokeLater(()->{JFrame frame=new JFrame(nombre);frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);frame.add(new JScrollPane(new JLabel(new ImageIcon(img))));frame.setSize(1050,625);frame.setLocationByPlatform(true);frame.setVisible(true);});
    }
}
