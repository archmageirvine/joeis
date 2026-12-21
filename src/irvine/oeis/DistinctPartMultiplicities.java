package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Partitions into bounded parts having pairwise distinct positive multiplicities.
 * @author Gregory Morse
 */
public class DistinctPartMultiplicities extends Sequence0 {

  private final int mMaxPart;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  /**
   * Construct the sequence.
   * @param maxPart largest allowed part size
   */
  protected DistinctPartMultiplicities(final int maxPart) {
    mMaxPart = maxPart;
  }

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(mCounts.length, 2));
    final int subsets = 1 << mMaxPart;
    final int[] weight = new int[subsets];
    final Z[][] series = new Z[subsets][size];
    Arrays.fill(series[0], Z.ZERO);
    series[0][0] = Z.ONE;
    for (int s = 1; s < subsets; ++s) {
      final int first = Integer.lowestOneBit(s);
      final int rest = s ^ first;
      weight[s] = weight[rest] + Integer.numberOfTrailingZeros(first) + 1;
      // The least part in the subset is either absent or in one
      // block of equal positive multiplicities in the inclusion-exclusion.
      System.arraycopy(series[rest], 0, series[s], 0, size);
      for (int t = rest; ; t = (t - 1) & rest) {
        final int b = t | first;
        final int w = weight[b];
        final int pairs = Integer.bitCount(t);
        final Z mu = Functions.FACTORIAL.z(pairs);
        for (int r = 0; r < w && r + w < size; ++r) {
          Z sum = Z.ZERO;
          for (int n = r + w; n < size; n += w) {
            sum = sum.add(series[s ^ b][n - w]);
            series[s][n] = series[s][n].signedAdd((pairs & 1) == 0, sum.multiply(mu));
          }
        }
        if (t == 0) {
          break;
        }
      }
    }
    mCounts = series[subsets - 1];
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      extend();
    }
    return mCounts[mN];
  }
}
