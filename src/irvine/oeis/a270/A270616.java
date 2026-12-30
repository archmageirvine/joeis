package irvine.oeis.a270;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A270616 Number of ordered ways to write n as the sum of a positive square, the square of a triangular number, and a generalized pentagonal number (A001318).
 * @author Gregory Morse
 */
public class A270616 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A270616() {
    super(1, false, k -> (k + 1L) * (k + 1L), k -> {
      final long t = k * (k + 1L) / 2;
      return t * t;
    }, A270594::generalizedPentagonal);
  }
}
