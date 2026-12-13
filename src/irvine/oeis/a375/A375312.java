package irvine.oeis.a375;

import irvine.oeis.TruncatedPolynomialUnitFactors;

/**
 * A375312 Irregular triangular array read by rows.  The n-th row gives the elementary divisors of the group of units in the quotient ring F_3[x]/&lt;x^n&gt;.
 * @author Gregory Morse
 */
public class A375312 extends TruncatedPolynomialUnitFactors {

  /** Construct the sequence. */
  public A375312() {
    super(3);
  }
}
