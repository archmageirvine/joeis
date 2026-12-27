package irvine.oeis.a368;

import irvine.oeis.triangle.TernaryMaskRows;

/**
 * A368225 Irregular table of nonnegative integers read by rows: the 1's in the binary expansion of n exactly match the nonzero digits in the balanced ternary expansions of the terms in the n-th row.
 * @author Gregory Morse
 */
public class A368225 extends TernaryMaskRows {

  /** Construct the sequence. */
  public A368225() {
    super(BALANCED_SUPPORT);
  }
}
