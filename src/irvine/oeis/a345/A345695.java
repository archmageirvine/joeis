package irvine.oeis.a345;

/**
 * A345695 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n with gcd(x,y)=1, write 1 = gcd(x,y) = u*x+v*y with u,v minimal; a(n) = m^2*s, where s is the population variance of the values of |v| and m is the number of such values.
 * @author Gregory Morse
 */
public class A345695 extends A345687 {

  /** Construct the sequence. */
  public A345695() {
    super(true, (u, v) -> Math.abs(v));
  }
}
