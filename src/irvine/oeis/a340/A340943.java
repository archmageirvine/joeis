package irvine.oeis.a340;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A340943 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^(4*n)/(1 - x*A(x)^n) = Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(4*n+3)).
 * @author Gregory Morse
 */
public class A340943 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A340943() {
    super(1, new int[] {4, 1, 0}, new int[] {1, 4, 3});
  }
}
