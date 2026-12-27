package irvine.oeis.a368;

import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A368239 Irregular table of nonnegative integers T(n, k), n &gt;= 0, k = 1..A080100(n), read by rows; the 1's in the binary expansion of n exactly match the 1's in the balanced ternary expansions of the terms in the n-th row.
 * @author Gregory Morse
 */
public class A368239 extends TernaryMaskRows {

  /** Construct the sequence. */
  public A368239() {
    super(BALANCED_ONES);
  }
}
