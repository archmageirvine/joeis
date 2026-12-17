package irvine.oeis.a147;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A147636 a(n) = least n-distinct-decimal-digit number such that the string formed by the last k digits is divisible by k for any 1&lt;=k&lt;=n.
 * @author Georg Fischer
 */
public class A147636 extends FiniteSequence {

  private final long[] mBest = new long[10];
  private final boolean mLargest;
  private final boolean mInitial;

  private void search(final long suffix, final long place, final int used, final int k) {
    for (int d = 0; d < 10; ++d) {
      final long n = place * d + suffix;
      if ((used & (1 << d)) == 0 && n % k == 0) {
        final int mask = used | (1 << d);
        // Leading zeroes are allowed in suffixes but not in the final number.
        if ((d != 0 || k == 1) && (!mInitial || mask == (1 << k) - 1)) {
          mBest[k - 1] = mLargest ? Math.max(mBest[k - 1], n) : Math.min(mBest[k - 1], n);
        }
        search(n, place * 10, mask, k + 1);
      }
    }
  }

  protected A147636(final boolean largest, final boolean initial) {
    super(1, FINITE, new Z[0]);
    mLargest = largest;
    mInitial = initial;
    Arrays.fill(mBest, largest ? 0 : Long.MAX_VALUE);
    search(0, 1, 0, 1);
    for (final long v : mBest) {
      add(Z.valueOf(v));
    }
  }

  /** Construct the sequence. */
  public A147636() {
    this(false, false);
  }
}
