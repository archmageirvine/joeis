package irvine.oeis.a160;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A160325 Number of ways to express n=0,1,2,... as the sum of a triangular number, an even square and a pentagonal number.
 * @author Gregory Morse
 */
public class A160325 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A160325() {
    super(0, false, k -> k * (k + 1L) / 2, k -> 4L * k * k, k -> k * (3L * k - 1) / 2);
  }
}
