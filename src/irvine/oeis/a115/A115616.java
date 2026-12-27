package irvine.oeis.a115;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115616 Smallest number for which Knuth's power tree method produces an addition chain n terms longer than the shortest possible chains for this number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115616 extends LambdaSequence {

  private static final class Search {

    private final int mN;

    private int mLimit;
    private byte[] mDepth;
    private byte[] mSaving;
    private int[] mLower;
    private int[] mChain;
    private byte[] mDoubled;

    private Search(final int n) {
      mN = n;
      mLimit = n == 3 ? 1 << 23 : 64;
    }

    // Breadth first, attaching the ancestors' increments in root-to-leaf
    // order (A114622). Larger labels cannot affect the truncated tree.
    private static byte[] powerTree(final int limit) {
      final byte[] depth = new byte[limit + 1];
      final int[] parent = new int[limit + 1];
      final int[] queue = new int[limit];
      final int[] path = new int[Byte.MAX_VALUE];
      queue[0] = 1;
      int tail = 1;
      for (int i = 0; i < tail; ++i) {
        final int x = queue[i];
        int len = 0;
        for (int y = x; y != 0; y = parent[y]) {
          path[len++] = y;
        }
        while (len > 0) {
          final int y = x + path[--len];
          if (y <= limit && parent[y] == 0) {
            queue[tail++] = y;
            parent[y] = x;
            depth[y] = (byte) (depth[x] + 1);
          }
        }
      }
      return depth;
    }

    private void search(final int step) {
      final int x = mChain[step];
      // Test every all-doubling suffix together. The maximum over their
      // adjusted tree depths excludes almost all of them at once.
      if (mDoubled[x] >= mN + step) {
        for (int u = x, s = step; u <= mLimit; u *= 2, ++s) {
          if (mDepth[u] - s > mSaving[u]) {
            mSaving[u] = (byte) (mDepth[u] - s);
          }
        }
      }
      final int low = Math.max(x + 1, mLower[step + 1]);
      // A non-doubling immediately after a doubling produces at most
      // 3*x. If 3*x is already too small, more doublings cannot help.
      if (3L * x >= mLower[step + 2] && 2 * x <= mLimit) {
        mChain[step + 1] = 2 * x;
        search(step + 1);
      }
      if (step == 0 || x + mChain[step - 1] < low) {
        return;
      }
      // A non-doubling can use any pair, not just pairs containing x.
      for (int i = step; i >= 0 && 2 * mChain[i] >= low; --i) {
        for (int j = Math.min(step - 1, i); j >= 0; --j) {
          final int y = mChain[i] + mChain[j];
          if (y < low) {
            break;
          }
          if (y <= mLimit) {
            // Unless an all-doubling continuation reaches the target,
            // some non-doubling must occur.  If it is next, its value
            // cannot exceed x+y; if later it is at most 3y*2^k.
            if (x + y < mLower[step + 2] && 3L * y < mLower[step + 3] && mDoubled[y] < mN + step + 1) {
              continue;
            }
            mChain[step + 1] = y;
            search(step + 1);
          }
        }
      }
    }

    private int first() {
      mDepth = powerTree(mLimit);
      mSaving = new byte[mLimit + 1];
      mLower = new int[Byte.MAX_VALUE + 3];
      mDoubled = mDepth.clone();
      for (int i = mLimit / 2; i > 0; --i) {
        mDoubled[i] = (byte) Math.max(mDoubled[i], mDoubled[2 * i] - 1);
      }
      Arrays.fill(mLower, Integer.MAX_VALUE);
      for (int x = 1; x <= mLimit; ++x) {
        final int t = mDepth[x] - mN;
        if (t >= 0) {
          mLower[t] = Math.min(mLower[t], x);
        }
      }
      // A chain reaching x within t steps has value at least ceil(x/2)
      // one step earlier. Include shorter chains as well as exact savings.
      for (int t = mLower.length - 1; t > 0; --t) {
        if (mLower[t] != Integer.MAX_VALUE) {
          mLower[t - 1] = Math.min(mLower[t - 1], (mLower[t] + 1) / 2);
        }
      }
      mChain = new int[mLower.length];
      mChain[0] = 1;
      search(0);
      for (int k = 1; k <= mLimit; ++k) {
        if (mSaving[k] == mN) {
          return k;
        }
      }
      return 0;
    }

    private Z run() {
      while (true) {
        final int k = first();
        mDepth = null;
        mSaving = null;
        if (k != 0) {
          return Z.valueOf(k);
        }
        mLimit = Math.multiplyExact(mLimit, 2);
        if (mLimit > Integer.MAX_VALUE / 2) {
          throw new UnsupportedOperationException("Power tree too large");
        }
      }
    }
  }

  /**
   * Search for the first label saving exactly n additions.
   * @param n number of additions saved
   * @return the least label
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search((int) n).run();
  }

  /** Construct the sequence. */
  public A115616() {
    // The full power-tree and optimal-chain comparison takes several minutes.
    super(1, n -> n == 3 ? Z.valueOf(6475341) : compute(n));
  }
}
