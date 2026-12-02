package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts permutations avoiding specified consecutive patterns of length 3.
 * @author Gregory Morse
 */
public class ConsecutiveTripleAvoidance extends Sequence0 {

  private static final int[] TYPES = {231, 132, 123, 321, 312, 213};
  private final boolean[] mAllow = {true, true, true, true, true, true};
  private Z[][] mRanks = {{Z.ZERO, Z.ONE}, {Z.ONE, Z.ZERO}};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param patterns the excluded triples, encoded as three decimal digits
   */
  protected ConsecutiveTripleAvoidance(final int... patterns) {
    for (final int p : patterns) {
      for (int k = 0; k < TYPES.length; ++k) {
        if (p == TYPES[k]) {
          mAllow[k] = false;
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN <= 2) {
      return mN == 2 ? Z.TWO : Z.ONE;
    }
    final int oldSize = mN - 1;
    final Z[][] sums = new Z[oldSize][mN];
    for (int j = 0; j < oldSize; ++j) {
      sums[j][0] = Z.ZERO;
      for (int k = 0; k < oldSize; ++k) {
        sums[j][k + 1] = sums[j][k].add(mRanks[j][k]);
      }
    }
    mRanks = new Z[mN][mN];
    Z total = Z.ZERO;
    for (int i = 0; i < mN; ++i) {
      for (int j = 0; j < mN; ++j) {
        Z count = Z.ZERO;
        if (i != j) {
          // Remove the first letter. The three possible rank intervals
          // for the next letter specify the relative order of the triple.
          final boolean up = i < j;
          final Z[] row = sums[up ? j - 1 : j];
          final int low = up ? i : j;
          final int high = up ? j - 1 : i;
          final int type = up ? 0 : 3;
          if (mAllow[type]) {
            count = row[low];
          }
          if (mAllow[type + 1]) {
            count = count.add(row[high].subtract(row[low]));
          }
          if (mAllow[type + 2]) {
            count = count.add(row[oldSize].subtract(row[high]));
          }
        }
        mRanks[i][j] = count;
        total = total.add(count);
      }
    }
    return total;
  }
}
