package irvine.oeis.a341;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A341376 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^(5*n)/(1 - x*A(x)^n) = Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(5*n+4)).
 * @author Gregory Morse
 */
public class A341376 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A341376() {
    super(1, new int[] {5, 1, 0}, new int[] {1, 5, 4});
  }
}
