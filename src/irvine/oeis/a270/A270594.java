package irvine.oeis.a270;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A270594 Number of ordered ways to write n as the sum of a triangular number, a positive square and the square of a generalized pentagonal number (A001318).
 * @author Gregory Morse
 */
public class A270594 extends SparseAdditiveCounts {

  static long generalizedPentagonal(final int k) {
    final long j = (k & 1) == 0 ? -k / 2 : (k + 1L) / 2;
    return j * (3 * j - 1) / 2;
  }

  /** Construct the sequence. */
  public A270594() {
    super(1, false, k -> k * (k + 1L) / 2, k -> (k + 1L) * (k + 1L), k -> {
      final long p = generalizedPentagonal(k);
      return p * p;
    });
  }
}
