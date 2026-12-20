package irvine.oeis.a093;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A093382 a(n) = length k of longest binary sequence x(1) ... x(k) such that for no n &lt;= i &lt; j &lt;= k/2 is x(i) ... x(2i) a subsequence of x(j) ... x(2j).
 * @author Georg Fischer
 */
public class A093382 extends Sequence1 {

  private int mN = 0;
  private boolean[] mBits = new boolean[32];

  private boolean forbidden(final int k) {
    final int j = (k + 1) / 2;
    for (int i = mN; i < j; ++i) {
      // Greedily match x(i)..x(2i) as a subsequence of x(j)..x(k).
      int a = i;
      for (int b = j; b <= k; ++b) {
        if (mBits[a] == mBits[b] && ++a > 2 * i) {
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    // The first n-1 bits are immaterial and complementation lets us fix x(n) = 0.
    int k = ++mN;
    mBits[k] = false;
    int best = k;
    while (true) {
      if ((k & 1) != 0) {
        // Only even lengths complete a window. An already forbidden
        // partial window rules out both extensions, not this odd length.
        best = Math.max(best, k);
      }
      if (!forbidden(k)) {
        if (++k == mBits.length) {
          mBits = Arrays.copyOf(mBits, Math.multiplyExact(k, 2));
        }
        mBits[k] = false;
      } else {
        while (k > mN && mBits[k]) {
          --k;
        }
        if (k == mN) {
          return Z.valueOf(best);
        }
        mBits[k] = true;
      }
    }
  }
}
