package irvine.oeis.a317;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317532 Regular triangle read by rows: T(n,k) is the number of multiset partitions of normal multisets of size n into k blocks, where a multiset is normal if it spans an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A317532 extends Sequence1 {

  private final boolean mStrict;
  private Z[][] mRows = new Z[1][];
  private int mN;
  private int mK;

  protected A317532(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A317532() {
    this(false);
  }

  /**
   * Weight for an alphabet of j labels when summing over initial intervals
   * of at most n labels, by inclusion-exclusion on unused labels.
   * @param n maximum number of labels
   * @param j alphabet size
   * @return signed weight
   */
  public static Z weight(final int n, final int j) {
    Z w = Z.ZERO;
    for (int k = n; k >= j; --k) {
      w = Binomial.binomial(k, j).subtract(w);
    }
    return w;
  }

  private void expand(final int size) {
    mRows = new Z[size + 1][size + 1];
    for (final Z[] row : mRows) {
      Arrays.fill(row, Z.ZERO);
    }
    for (int j = 1; j <= size; ++j) {
      final Z w = weight(size, j);
      final Z[][] p = new Z[size + 1][size + 1];
      for (final Z[] row : p) {
        Arrays.fill(row, Z.ZERO);
      }
      p[0][0] = Z.ONE;
      // For each block size d, choose r blocks from the available multisets.
      for (int d = 1; d <= size; ++d) {
        final Z types = Binomial.binomial(j + d - 1, d);
        Z choices = Z.ONE;
        final Z[] counts = new Z[size / d + 1];
        for (int r = 1; r < counts.length; ++r) {
          choices = choices.multiply(types.add(mStrict ? 1 - r : r - 1)).divide(r);
          counts[r] = choices;
        }
        for (int n = size; n >= d; --n) {
          for (int r = 1; r * d <= n; ++r) {
            final int rest = n - r * d;
            for (int k = 0; k <= rest; ++k) {
              if (!p[rest][k].isZero()) {
                p[n][k + r] = p[n][k + r].add(p[rest][k].multiply(counts[r]));
              }
            }
          }
        }
      }
      for (int n = 1; n <= size; ++n) {
        for (int k = 1; k <= n; ++k) {
          mRows[n][k] = mRows[n][k].add(w.multiply(p[n][k]));
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      if (++mN == mRows.length) {
        expand(2 * mN - 1);
      }
    }
    return mRows[mN][mK];
  }
}
