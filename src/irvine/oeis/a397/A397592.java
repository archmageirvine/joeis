package irvine.oeis.a397;

import irvine.oeis.gf.ScaledPowerCoefficientSum;

/**
 * A397592 G.f. A(x) such that the sum of the first n coefficients in A(x/n)^n equals 2^(n-1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A397592 extends ScaledPowerCoefficientSum {

  /** Construct the sequence. */
  public A397592() {
    super(2, 0);
  }
}
