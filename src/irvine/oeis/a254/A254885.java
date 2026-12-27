package irvine.oeis.a254;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A254885 Number of ways to write n as the sum of two squares and a positive triangular number.
 * @author Gregory Morse
 */
public class A254885 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A254885() {
    super(1, true, k -> (k + 1L) * (k + 2L) / 2);
  }
}
