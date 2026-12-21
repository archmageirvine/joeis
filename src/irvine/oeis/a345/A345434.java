package irvine.oeis.a345;

import irvine.oeis.BezoutCoefficientSum;

/**
 * A345434 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n, write gcd(x,y) = u*x+v*y with u,v minimal; a(n) = sum of the values of u^2+v^2.
 * @author Gregory Morse
 */
public class A345434 extends BezoutCoefficientSum {

  /** Construct the sequence. */
  public A345434() {
    super(false, (u, v) -> u * u + v * v);
  }
}
