package irvine.oeis.a133;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A133254 Sums of a triangular number A000217 &gt; 0 and a square A000290 &gt; 0.
 * @author Gregory Morse
 */
public class A133254 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A133254() {
    super(1, 0, new SparseAdditiveCounts(0, false, k -> (k + 1L) * (k + 1L), k -> (k + 1L) * (k + 2L) / 2), k -> k.signum() > 0);
  }
}
