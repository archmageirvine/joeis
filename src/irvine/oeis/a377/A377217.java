package irvine.oeis.a377;

import irvine.oeis.recur.DiagonalPowerSeries;

/**
 * A377217 Expansion of the o.g.f. A(x) defined by [x^n] A(x)^(6*n) = (3*n)!/n!^3 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A377217 extends DiagonalPowerSeries {

  /** Construct the sequence. */
  public A377217() {
    super(3, 6);
  }
}
