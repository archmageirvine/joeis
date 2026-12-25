package irvine.oeis.a340;

import irvine.oeis.gf.GeometricPowerSeriesEquation;

/**
 * A340895 G.f. A(x) satisfies: Sum_{n&gt;=0} x^n*A(x)^(3*n)/(1 - x*A(x)^n)  =  Sum_{n&gt;=0} x^n*A(x)^n/(1 - x*A(x)^(3*n+2)).
 * @author Gregory Morse
 */
public class A340895 extends GeometricPowerSeriesEquation {

  /** Construct the sequence. */
  public A340895() {
    super(1, new int[] {3, 1, 0}, new int[] {1, 3, 2});
  }
}
