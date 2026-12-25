package irvine.oeis.a397;

import irvine.oeis.gf.ScaledPowerCoefficientSum;

/**
 * A397595 G.f. A(x) such that the sum of the first n coefficients in A(x/n)^n equals 5^(n-1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A397595 extends ScaledPowerCoefficientSum {

  /** Construct the sequence. */
  public A397595() {
    super(5, 0);
  }
}
