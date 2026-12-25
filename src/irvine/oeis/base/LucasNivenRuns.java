package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Niven runs for greedy and lazy Lucas representations.
 * @author Gregory Morse
 */
public class LucasNivenRuns extends RepresentationNivenRuns {

  private static final int CUTOFF = 1 << 19;
  private static final int SUFFIX = 21;
  private static final long[] LUCAS = bases();
  private static final long[] MIN = limits(true);
  private static final long[] MAX = limits(false);
  private static final byte[][] SUFFIX_COUNTS = suffixCounts();
  private static final byte[] GREEDY = small(false);
  private static final byte[] LAZY = small(true);

  private final boolean mLazy;

  /**
   * Construct the starts of qualifying runs.
   * @param lazy true to use the lazy representation
   * @param length run length
   */
  protected LucasNivenRuns(final boolean lazy, final int length) {
    super(length);
    mLazy = lazy;
  }

  private static long[] bases() {
    final List<Long> terms = new ArrayList<>();
    long a = 2;
    long b = 1;
    while (a <= 1L << 60) {
      terms.add(a);
      final long c = a + b;
      a = b;
      b = c;
    }
    return terms.stream().mapToLong(Long::longValue).toArray();
  }

  private static long[] limits(final boolean minimum) {
    final long[] res = new long[LUCAS.length + 1];
    res[1] = minimum ? 0 : 2;
    for (int k = 2; k < res.length; ++k) {
      res[k] = minimum ? Math.min(LUCAS[k - 1] + res[k - 1], LUCAS[k - 2] + res[k - 2]) : LUCAS[k - 1] + res[k - 1];
    }
    return res;
  }

  private static boolean contains(final int width, final long n) {
    // No-00 suffixes fill an interval, except for minimum+1 at odd widths.
    return n >= MIN[width] && n <= MAX[width] && ((width & 1) == 0 || n != MIN[width] + 1);
  }

  private static boolean canAppendZero(final int width, final long n) {
    return width == 0 ? n == 0 : contains(width - 1, n - LUCAS[width - 1]);
  }

  private static byte[][] suffixCounts() {
    final byte[][] cnt = new byte[SUFFIX + 1][];
    cnt[0] = new byte[1];
    for (int k = 1; k <= SUFFIX; ++k) {
      cnt[k] = new byte[(int) MAX[k] + 1];
      for (int n = (int) MIN[k]; n < cnt[k].length; ++n) {
        if (contains(k, n)) {
          final int width = k - 1;
          if (canAppendZero(width, n)) {
            cnt[k][n] = width == 0 ? 0 : (byte) (1 + cnt[width - 1][n - (int) LUCAS[width - 1]]);
          } else {
            cnt[k][n] = (byte) (1 + cnt[width][n - (int) LUCAS[width]]);
          }
        }
      }
    }
    return cnt;
  }

  private static int lazyWeight(long n) {
    int low = 0;
    int high = LUCAS.length - 1;
    while (low < high) {
      final int k = (low + high) >>> 1;
      if (MAX[k + 1] >= n) {
        high = k;
      } else {
        low = k + 1;
      }
    }
    while (!contains(low, n - LUCAS[low])) {
      ++low;
    }
    // Choose the shortest word, then choose the lexicographically least suffix.
    n -= LUCAS[low];
    int sum = 1;
    while (low > SUFFIX) {
      --low;
      if (canAppendZero(low, n)) {
        --low;
      }
      n -= LUCAS[low];
      ++sum;
    }
    return sum + SUFFIX_COUNTS[low][(int) n];
  }

  private static byte[] small(final boolean lazy) {
    final byte[] w = new byte[CUTOFF];
    if (lazy) {
      for (int n = 1; n < w.length; ++n) {
        w[n] = (byte) lazyWeight(n);
      }
    } else {
      w[1] = 1;
      w[2] = 1;
      int k = 2;
      for (int n = 3; n < w.length; ++n) {
        if (n == LUCAS[k + 1]) {
          ++k;
        }
        w[n] = (byte) (1 + w[n - (int) LUCAS[k]]);
      }
    }
    return w;
  }

  @Override
  protected int weight(long n) {
    if (mLazy) {
      return n < CUTOFF ? LAZY[(int) n] : lazyWeight(n);
    }
    int sum = 0;
    if (n >= CUTOFF) {
      int k = java.util.Arrays.binarySearch(LUCAS, 2, LUCAS.length, n);
      if (k < 0) {
        k = -k - 2;
      }
      while (n >= CUTOFF) {
        final long d = LUCAS[k--];
        if (n >= d) {
          n -= d;
          ++sum;
        }
      }
    }
    return sum + GREEDY[(int) n];
  }

  private boolean contains(final List<Z> min, final List<Z> max, final int width, final Z n) {
    return n.compareTo(min.get(width)) >= 0 && n.compareTo(max.get(width)) <= 0
      && ((width & 1) == 0 || !n.equals(min.get(width).add(1)));
  }

  @Override
  protected int weight(Z n) {
    if (n.bitLength() <= 52) {
      return weight(n.longValueExact());
    }
    final List<Z> base = new ArrayList<>();
    final List<Z> min = new ArrayList<>();
    final List<Z> max = new ArrayList<>();
    Z a = Z.TWO;
    Z b = Z.ONE;
    min.add(Z.ZERO);
    max.add(Z.ZERO);
    do {
      final int k = base.size();
      base.add(a);
      max.add(max.get(k).add(a));
      min.add(k == 0 ? Z.ZERO : min.get(k).add(a).min(min.get(k - 1).add(base.get(k - 1))));
      final Z c = a.add(b);
      a = b;
      b = c;
    } while (mLazy ? !contains(min, max, base.size() - 1, n.subtract(base.get(base.size() - 1)))
      : a.compareTo(n) <= 0 || base.size() < 3);
    int k = base.size() - 1;
    int sum = 1;
    n = n.subtract(base.get(k));
    if (mLazy) {
      while (k > SUFFIX) {
        --k;
        if (contains(min, max, k - 1, n.subtract(base.get(k - 1)))) {
          --k;
        }
        n = n.subtract(base.get(k));
        ++sum;
      }
      return sum + SUFFIX_COUNTS[k][n.intValueExact()];
    }
    while (n.bitLength() > 52) {
      final Z d = base.get(--k);
      if (n.compareTo(d) >= 0) {
        n = n.subtract(d);
        ++sum;
      }
    }
    return sum + weight(n.longValueExact());
  }
}
