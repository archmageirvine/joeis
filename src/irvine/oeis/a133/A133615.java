package irvine.oeis.a133;

import irvine.oeis.base.DecimalPowerFixedPoint;

/**
 * A133615 Unique sequence of digits a(0), a(1), a(2), ... such that for all k &gt;= 2, the number A(k) := Sum_{n = 0..k-1} a(n)*10^n satisfies 5^A(k) == A(k) (mod 10^k).
 * @author Gregory Morse
 */
public class A133615 extends DecimalPowerFixedPoint {

  /** Construct the sequence. */
  public A133615() {
    super(5);
  }
}
