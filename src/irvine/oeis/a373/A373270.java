package irvine.oeis.a373;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373270 Triangle read by rows: T(n,k) is the sum for all integer partitions of n of length k of the number of different multiplicities.
 * @author Gregory Morse
 */
public class A373270 extends Sequence1 {

  private final boolean mWeighted;
  private Z[][] mRows = new Z[1][];
  private int mN;
  private int mK;

  protected A373270(final boolean weighted) {
    mWeighted = weighted;
  }

  /** Construct the sequence. */
  public A373270() {
    this(false);
  }

  private void expand(final int size) {
    mRows = new Z[size][size];
    final Z[][] all = new Z[size][size];
    final Z[][] prefix = new Z[size][size];
    Arrays.fill(prefix[0], Z.ONE);
    for (final Z[] row : mRows) {
      Arrays.fill(row, Z.ZERO);
    }
    // Count partitions avoiding multiplicity m (m = 0 means unrestricted).
    // Subtract 1 from every part. The number of parts lost must not be m.
    for (int m = 0; m < size; ++m) {
      for (int n = 1; n < size; ++n) {
        prefix[n][0] = Z.ZERO;
        for (int k = 1; k <= n; ++k) {
          final Z[] row = prefix[n - k];
          Z count = row[Math.min(k, n - k)];
          if (m > 0 && k >= m && k - m <= n - k) {
            count = count.subtract(row[k - m]);
            if (k > m) {
              count = count.add(row[k - m - 1]);
            }
          }
          prefix[n][k] = prefix[n][k - 1].add(count);
          if (m == 0) {
            all[n][k] = count;
          } else if (k >= m) {
            final Z with = all[n][k].subtract(count);
            mRows[n][k] = mRows[n][k].add(mWeighted ? with.multiply(m) : with);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      if (++mN == mRows.length) {
        expand(2 * mN);
      }
    }
    return mRows[mN][mK];
  }
}
