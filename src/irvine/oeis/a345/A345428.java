package irvine.oeis.a345;

import irvine.oeis.BezoutCoefficientSum;

/**
 * A345428 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n, write gcd(x,y) = u*x+v*y with u,v minimal; a(n) = sum of the values of u+v.
 * @author Gregory Morse
 */
public class A345428 extends BezoutCoefficientSum {

  /** Construct the sequence. */
  public A345428() {
    super(false, (u, v) -> u + v);
  }
}
