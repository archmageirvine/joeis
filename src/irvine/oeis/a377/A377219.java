package irvine.oeis.a377;

import irvine.oeis.recur.DiagonalPowerSeries;

/**
 * A377219 Expansion of the o.g.f. A(x) defined by [x^n] A(x)^(120*n) = (5*n)!/n!^5 for n &gt;= 0.
 * @author Gregory Morse
 */
public class A377219 extends DiagonalPowerSeries {

  /** Construct the sequence. */
  public A377219() {
    super(5, 120);
  }
}
