package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;

/**
 * Augmentation of a triangular array as defined in A193091.
 * @author Gregory Morse
 */
public class AugmentedTriangle extends Triangle {

  private final BiFunction<Integer, Integer, Z> mP;

  /**
   * Construct the augmentation.
   * @param offset sequence offset
   * @param triangle source array indexed from (0,0)
   */
  protected AugmentedTriangle(final int offset, final BiFunction<Integer, Integer, Z> triangle) {
    setOffset(offset);
    mP = triangle;
  }

  /**
   * Construct the augmentation.
   * @param offset sequence offset
   * @param triangle source array read by rows
   */
  protected AugmentedTriangle(final int offset, final Sequence triangle) {
    setOffset(offset);
    final DirectSequence seq = DirectSequence.forceCreate(0, triangle);
    mP = (n, k) -> seq.a(n * (n + 1L) / 2 + k);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < n && j <= k; ++j) {
      sum = sum.add(get(n - 1, j).multiply(mP.apply(n - j, k - j)));
    }
    return sum;
  }
}
