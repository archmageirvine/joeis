package irvine.oeis.a144;

import irvine.oeis.base.DecimalPowerFixedPoint;

/**
 * A144543 Unique sequence of digits a(0), a(1), a(2), .. such that for all k &gt;= 2, the number A(k) := Sum_{n = 0..k-1 } a(n)*10^n satisfies 15^A(k) == A(k) mod 10^k.
 * @author Gregory Morse
 */
public class A144543 extends DecimalPowerFixedPoint {

  /** Construct the sequence. */
  public A144543() {
    super(15);
  }
}
