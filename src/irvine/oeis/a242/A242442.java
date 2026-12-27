package irvine.oeis.a242;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A242442 Number of ways of writing n, a positive integer, as an unordered sum of a triangular number (A000217), an odd square (A016754) and a pentagonal number (A000326).
 * @author Gregory Morse
 */
public class A242442 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A242442() {
    super(1, false, k -> k * (k + 1L) / 2, k -> (2L * k + 1) * (2L * k + 1), k -> k * (3L * k - 1) / 2);
  }
}
