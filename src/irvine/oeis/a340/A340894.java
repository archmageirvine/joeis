package irvine.oeis.a340;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A340894 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^(2*n)/(1 - x*A(x)^n)  =  Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(2*n+1)).
 * @author Gregory Morse
 */
public class A340894 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A340894() {
    super(1, new int[] {2, 1, 0}, new int[] {1, 2, 1});
  }
}
