class circle
{
  double r;

circle (double radius) {
   r=radius;
}
 circle (circle c) {
   r=c.r;
}
 void area() {
   System.out.println(3.14*r*r);
}
  public static void main(String[] args) {
    circle c1 = new circle(4);
    circle c2 = new circle(c1);
    c2.area();
}
}
