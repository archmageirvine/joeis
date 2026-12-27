package irvine.oeis.a254;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A254668 Number of ways to write n as the sum of a square, a second pentagonal number, and a hexagonal number.
 * @author Gregory Morse
 */
public class A254668 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A254668() {
    super(0, false, k -> (long) k * k, k -> k * (3L * k + 1) / 2, k -> k * (2L * k - 1));
  }
}
