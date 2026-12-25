package irvine.oeis.a377;

import irvine.oeis.recur.DiagonalPowerSeries;

/**
 * A377218 Expansion of the o.g.f. A(x) defined by [x^n] A(x)^(24*n) = (4*n)!/n!^4 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A377218 extends DiagonalPowerSeries {

  /** Construct the sequence. */
  public A377218() {
    super(4, 24);
  }
}
