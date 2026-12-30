package irvine.oeis.partition;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sum a weight over the parts of all partitions with a fixed number of parts.
 * @author Gregory Morse
 */
public class FixedPartTotals extends Sequence0 {

  private final IntUnaryOperator mWeight;
  private final Z[][][] mSums;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param parts number of parts
   * @param weight contribution of each occurrence of a part
   */
  protected FixedPartTotals(final int parts, final IntUnaryOperator weight) {
    mWeight = weight;
    mSums = new Z[parts][][];
    for (int r = 0; r < parts; ++r) {
      mSums[r] = new Z[r][];
      for (int k = 1; k <= r; ++k) {
        mSums[r][k - 1] = new Z[k];
        Arrays.fill(mSums[r][k - 1], Z.ZERO);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    // Count the j-th occurrence of a part by deleting j copies, leaving r parts.
    for (int r = 0; r < mSums.length && r < mN; ++r) {
      final int j = mSums.length - r;
      final int n = mN - r;
      Z t = n % j == 0 ? Z.valueOf(mWeight.applyAsInt(n / j)) : Z.ZERO;
      // The remaining parts contribute x^r / product(1-x^k, k=1..r).
      for (final Z[] row : mSums[r]) {
        final int i = n % row.length;
        t = t.add(row[i]);
        row[i] = t;
      }
      total = total.add(t);
    }
    return total;
  }
}
