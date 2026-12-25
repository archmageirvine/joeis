package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Weighted sandpile counts from the triangular-shifted product generating function.
 * @author Gregory Morse
 */
public class SandpileProductCount extends AbstractSequence {

  private final boolean mOrderedPair;
  private Z[] mCoefficients = {Z.ZERO};
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param orderedPair use the weight n(n-1) instead of n
   */
  protected SandpileProductCount(final int offset, final boolean orderedPair) {
    super(offset);
    mN = offset - 1;
    mOrderedPair = orderedPair;
  }

  private void prepare(final int limit) {
    final Z[] counts = new Z[limit + 1];
    Arrays.fill(counts, Z.ZERO);
    Z[] product = counts.clone();
    product[0] = Z.ONE;
    for (int k = 1, degree = 1; degree <= limit; degree += ++k) {
      final Z[] next = new Z[limit + 1 - degree];
      Z shifted = Z.ZERO;
      for (int j = 0; j < next.length; ++j) {
        next[j] = product[j];
        if (j >= k) {
          next[j] = next[j].add(next[j - k]);
          // Remove the contribution from the x term of the factor.
          if (j > k) {
            next[j] = next[j].subtract(product[j - k - 1]);
          }
        }
        next[j] = next[j].add(shifted);
        counts[degree + j] = counts[degree + j].add(next[j]);
        shifted = product[j];
      }
      product = next;
    }
    mCoefficients = counts;
  }

  @Override
  public Z next() {
    ++mN;
    if (mN + 1 >= mCoefficients.length) {
      prepare(2 * mN + 2);
    }
    return mCoefficients[mN + 1].multiply(mOrderedPair ? (long) mN * (mN - 1) : mN);
  }
}
