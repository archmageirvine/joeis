package irvine.oeis.a397;

import irvine.oeis.gf.ScaledPowerCoefficientSum;

/**
 * A397593 G.f. A(x) such that the sum of the first n coefficients in A(x/n)^n equals 3^(n-1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A397593 extends ScaledPowerCoefficientSum {

  /** Construct the sequence. */
  public A397593() {
    super(3, 0);
  }
}
