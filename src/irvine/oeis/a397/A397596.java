package irvine.oeis.a397;

import irvine.oeis.gf.ScaledPowerCoefficientSum;

/**
 * A397596 G.f. A(x) such that the sum of the first n coefficients in A(x/n)^n equals n^(n-1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A397596 extends ScaledPowerCoefficientSum {

  /** Construct the sequence. */
  public A397596() {
    super(0, 0);
  }
}
