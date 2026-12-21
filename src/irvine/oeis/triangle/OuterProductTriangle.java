package irvine.oeis.triangle;

import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Outer product of two sequences read by antidiagonals.
 * @author Gregory Morse
 */
public class OuterProductTriangle extends LambdaTable {

  /**
   * Construct the triangle with entries <code>a(n-k) * b(k)</code>.
   * @param offset sequence offset
   * @param a first sequence
   * @param b second sequence
   */
  public OuterProductTriangle(final int offset, final Sequence a, final Sequence b) {
    super(offset, 0, n -> new Integer[] {0, n}, null);
    final MemorySequence left = MemorySequence.cachedSequence(a);
    final MemorySequence right = MemorySequence.cachedSequence(b);
    mLambda = (n, k) -> left.a(n - k).multiply(right.a(k));
  }
}
