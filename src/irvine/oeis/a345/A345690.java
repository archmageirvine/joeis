package irvine.oeis.a345;

/**
 * A345690 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n, write gcd(x,y) = u*x+v*y with u,v minimal; a(n) = n^4*s, where s is the population variance of the values of |v|.
 * @author Gregory Morse
 */
public class A345690 extends A345687 {

  /** Construct the sequence. */
  public A345690() {
    super(false, (u, v) -> Math.abs(v));
  }
}
