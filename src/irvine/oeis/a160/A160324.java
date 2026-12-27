package irvine.oeis.a160;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A160324 Number of ways to express n as the sum of a square, a pentagonal number and a hexagonal number.
 * @author Gregory Morse
 */
public class A160324 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A160324() {
    super(0, false, k -> (long) k * k, k -> k * (3L * k - 1) / 2, k -> k * (2L * k - 1));
  }
}
