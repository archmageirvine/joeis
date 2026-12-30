package irvine.oeis.a059;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Permutation;

/**
 * A059119 Triangle a(n,m)=number of m-element antichains on a labeled n-set; number of monotone n-variable Boolean functions with m mincuts (lower units), m=0..binomial(n,floor(n/2)).
 * @author Gregory Morse
 */
public class A059119 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;
  private int mWidth = -1;
  private long[] mRow;

  // Separate sets according to membership of the last point. The sets
  // omitting it generate an upset; those containing it must form an
  // antichain in the complementary ideal. Group ideals by relabeling.
  private static final class Ideals {
    private final long[] mBelow;
    private final long[][] mAction;
    private final Map<Long, long[]> mCache = new HashMap<>();

    private Ideals(final int n) {
      mBelow = new long[1 << n];
      for (int i = 0; i < mBelow.length; ++i) {
        for (int j = i; j != 0; j = (j - 1) & i) {
          mBelow[i] |= 1L << j;
        }
        mBelow[i] |= 1;
      }
      mCache.put(0L, new long[] {1});
      final Permutation perm = new Permutation(n);
      mAction = new long[Functions.FACTORIAL.i(n)][];
      for (int k = 0; k < mAction.length; ++k) {
        final int[] p = perm.next();
        // Precompute the image of each byte of a subset-family mask.
        final long[] image = new long[((mBelow.length + 7) / 8) * 256];
        for (int i = 0; i < mBelow.length; ++i) {
          int j = 0;
          for (int b = 0; b < n; ++b) {
            j |= ((i >>> b) & 1) << p[b];
          }
          for (int v = 0; v < 256; ++v) {
            if ((v & (1 << (i & 7))) != 0) {
              image[256 * (i / 8) + v] |= 1L << j;
            }
          }
        }
        mAction[k] = image;
      }
    }

    private void insert(final long mask, final Map<Long, Long> next) {
      long best = mask;
      int stabilizer = 0;
      for (final long[] image : mAction) {
        long t = 0;
        int i = 0;
        for (long u = mask; u != 0; u >>>= 8) {
          t |= image[i + (int) (u & 255)];
          i += 256;
        }
        best = Math.min(best, t);
        if (t == mask) {
          ++stabilizer;
        }
      }
      next.put(best, (long) mAction.length / stabilizer);
    }

    // Include or exclude a maximal element.
    private long[] count(final long mask) {
      final long[] old = mCache.get(mask);
      if (old != null) {
        return old;
      }
      final int i = Long.SIZE - 1 - Long.numberOfLeadingZeros(mask);
      final long[] a = count(mask ^ (1L << i));
      final long[] b = count(mask & ~mBelow[i]);
      final long[] res = Arrays.copyOf(a, Math.max(a.length, b.length + 1));
      for (int k = 0; k < b.length; ++k) {
        res[k + 1] += b[k];
      }
      mCache.put(mask, res);
      return res;
    }

    private long[] row(final int width) {
      final long[] res = new long[width + 1];
      Map<Long, Long> level = new HashMap<>();
      level.put(0L, 1L);
      while (!level.isEmpty()) {
        final Map<Long, Long> next = new HashMap<>();
        for (final Map.Entry<Long, Long> entry : level.entrySet()) {
          final long mask = entry.getKey();
          int minimal = 0;
          for (int i = 0; i < mBelow.length; ++i) {
            if ((mBelow[i] & ~mask) == (1L << i)) {
              ++minimal;
              insert(mask | (1L << i), next);
            }
          }
          final long[] f = count(mask);
          for (int k = 0; k < f.length; ++k) {
            res[minimal + k] += entry.getValue() * f[k];
          }
        }
        level = next;
      }
      return res;
    }
  }

  @Override
  public Z next() {
    if (mM > mWidth) {
      ++mN;
      mWidth = Binomial.binomial(mN, mN / 2).intValueExact();
      mM = 0;
      // Up to seven points, the half lattice fits in a word and
      // even the total number of antichains fits in a long.
      mRow = mN >= 1 && mN <= 7 ? new Ideals(mN - 1).row(mWidth) : null;
    }
    if (mRow != null) {
      return Z.valueOf(mRow[mM++]);
    }
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : A059048.weights(mM).entrySet()) {
      sum = sum.add(e.getValue().multiply(Z.valueOf(e.getKey()).pow(mN)));
    }
    return sum.divide(Functions.FACTORIAL.z(mM++));
  }
}
