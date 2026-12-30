package irvine.oeis.a240;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A240088 The number of ways of writing n as an ordered sum of a triangular number (A000217), a square (A000290) and a pentagonal number (A000326).
 * @author Gregory Morse
 */
public class A240088 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A240088() {
    super(0, false, k -> k * (k + 1L) / 2, k -> (long) k * k, k -> k * (3L * k - 1) / 2);
  }
}
