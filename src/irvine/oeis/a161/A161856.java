package irvine.oeis.a161;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A161856 Triangle read by rows in which row n lists the coefficients of the interpolating polynomial for its divisors of n.
 * @author Gregory Morse
 */
public class A161856 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A161856() {
    super(1, 1, n -> newton(divisors(n)));
  }
}
