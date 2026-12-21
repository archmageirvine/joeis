package irvine.oeis.a345;

import irvine.oeis.BezoutCoefficientSum;

/**
 * A345430 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n, with gcd(x,y)=1, write 1 = gcd(x,y) = u*x+v*y with u,v minimal; a(n) = sum of the values of |v|.
 * @author Gregory Morse
 */
public class A345430 extends BezoutCoefficientSum {

  /** Construct the sequence. */
  public A345430() {
    super(true, (u, v) -> Math.abs(v));
  }
}
