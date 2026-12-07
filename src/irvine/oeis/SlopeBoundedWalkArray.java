package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts walks p with 0 &lt;= p(i) &lt;= k*i and bounded steps.
 * @author Gregory Morse
 */
public class SlopeBoundedWalkArray extends UpperLeftTriangle {

  private final boolean mStrict;
  private final Map<Integer, Walk> mWalks = new HashMap<>();

  /**
   * Construct the array with walk length n and step bound k.
   * @param strict forbid steps exactly -k
   */
  public SlopeBoundedWalkArray(final boolean strict) {
    super(1, 1, 1, -1);
    mStrict = strict;
    hasRAM(true);
  }

  private final class Walk extends MemorySequence {
    private final int mK;
    private Z[] mCounts = {Z.ONE};

    private Walk(final int k) {
      super(1);
      mK = k;
    }

    @Override
    protected Z computeNext() {
      final Z[] sums = new Z[mCounts.length + 1];
      sums[0] = Z.ZERO;
      for (int i = 0; i < mCounts.length; ++i) {
        sums[i + 1] = sums[i].add(mCounts[i]);
      }
      final Z[] next = new Z[mCounts.length + mK];
      for (int j = 0; j < next.length; ++j) {
        final int lo = Math.max(0, j - mK);
        final int hi = Math.min(mCounts.length, j + mK + (mStrict ? 0 : 1));
        next[j] = sums[hi].subtract(sums[lo]);
      }
      final Z total = sums[mCounts.length];
      mCounts = next;
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mWalks.computeIfAbsent(k, Walk::new).a(n);
  }
}
