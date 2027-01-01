package irvine.oeis.a332;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A332836 Number of compositions of n whose run-lengths are weakly increasing.
 * @author Gregory Morse
 */
public class A332836 extends Sequence0 {

  private static final class Counts {
    private final Z[] mTotal;
    private final Z[][] mEnding;

    private Counts(final int limit) {
      mTotal = new Z[limit + 1];
      Arrays.fill(mTotal, Z.ZERO);
      mEnding = new Z[limit + 1][];
      for (int k = 1; k <= limit; ++k) {
        mEnding[k] = new Z[limit + 1 - k];
        Arrays.fill(mEnding[k], Z.ZERO);
      }
    }

    private Z allowed(final int n, final int k) {
      return mTotal[n].subtract(mEnding[k][n]);
    }

    private void update(final int n, final int k, final Z count) {
      mTotal[n] = mTotal[n].add(count);
      if (n < mEnding[k].length) {
        mEnding[k][n] = mEnding[k][n].add(count);
      }
    }
  }

  private final boolean mUnimodal;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  protected A332836(final boolean unimodal) {
    mUnimodal = unimodal;
  }

  /** Construct the sequence. */
  public A332836() {
    this(false);
  }

  private void build(final int limit) {
    final Counts up = new Counts(limit);
    up.mTotal[0] = Z.ONE;
    // Append runs in order of length. A new run must change the part size.
    for (int len = 1; len <= limit; ++len) {
      for (int n = len; n <= limit; ++n) {
        for (int k = 1; k <= n / len; ++k) {
          up.update(n, k, up.allowed(n - k * len, k));
        }
      }
    }
    mCounts = up.mTotal;
    if (mUnimodal) {
      final Counts down = new Counts(limit);
      for (int len = limit; len > 0; --len) {
        // Extend the descending side of a higher peak with runs of this length.
        for (int n = len; n <= limit; ++n) {
          for (int k = 1; k <= n / len; ++k) {
            down.update(n, k, down.allowed(n - k * len, k));
          }
        }
        // Transfer increasing prefixes ending at the last occurrence of their maximum.
        for (int n = limit; n >= len; --n) {
          for (int k = 1; k <= n / len; ++k) {
            final Z count = up.allowed(n - k * len, k);
            up.update(n, k, count.negate());
            down.update(n, k, count);
          }
        }
      }
      down.mTotal[0] = Z.ONE;
      mCounts = down.mTotal;
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(mN + mN / 2);
    }
    return mCounts[mN];
  }
}
