package irvine.oeis.a341;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A341958 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(n+4))  =  Sum_{n&gt;=0} x^n*A(x)^(2*n)/(1 - x*A(x)^(5*n+3)).
 * @author Gregory Morse
 */
public class A341958 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A341958() {
    super(2, new int[] {1, 1, 4}, new int[] {2, 5, 3});
  }
}
