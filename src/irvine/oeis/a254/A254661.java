package irvine.oeis.a254;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A254661 Number of ways to write n as the sum of a triangular number, an even square and a second pentagonal number.
 * @author Gregory Morse
 */
public class A254661 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A254661() {
    super(0, false, k -> k * (k + 1L) / 2, k -> 4L * k * k, k -> k * (3L * k + 1) / 2);
  }
}
