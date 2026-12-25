package irvine.oeis.a350;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A350117 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(n+4)) = Sum_{n&gt;=0} x^n*A(x)^(2*n)/(1 - x*A(x)^(3*n+3)).
 * @author Gregory Morse
 */
public class A350117 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A350117() {
    super(1, new int[] {1, 1, 4}, new int[] {2, 3, 3});
  }
}
