package irvine.oeis.a380;

import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A380180 Irregular table T(n, k), n &gt;= 0, k = 1..2^A005812(n); the n-th row lists the integers m (possibly negative) such that the nonzero digits in the balanced ternary expansion of m appear in the balanced ternary expansion of n.
 * @author Gregory Morse
 */
public class A380180 extends TernaryMaskRows {

  /** Construct the sequence. */
  public A380180() {
    super(SUBWORD);
  }
}
