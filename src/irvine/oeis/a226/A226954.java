package irvine.oeis.a226;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A226954 Numbers m such that there are at least 7 distinct triples (k, k+m, k+2*m) of squares.
 * @author Georg Fischer
 */
public class A226954 extends Sequence1 {

  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 0;

  // If the three roots are x, y, z, then (z+x)/2 and (z-x)/2
  // are the legs of a right triangle with hypotenuse y. The common
  // difference is twice the product of the legs.
  private int collect(final long[] values, final long lo, final long hi) {
    int count = 0;
    for (long u = 2; u * u - 1 <= hi / (4 * u); ++u) {
      // v * (u-v) >= u * min(v, u-v) / 2.
      final long bound = hi / (2 * u * u * u);
      for (long h = 1; h <= bound && 2 * h <= u; ++h) {
        for (int side = 0; side < (2 * h == u ? 1 : 2); ++side) {
          final long v = side == 0 ? h : u - h;
          if (((u - v) & 1) == 0) {
            continue;
          }
          final long a = 4 * u * v;
          final long b = (u - v) * (u + v);
          if (b <= hi / a && Functions.GCD.l(u, v) == 1) {
            final long d = a * b;
            for (long k = Functions.SQRT.l(lo / d) + 1; k * k <= hi / d; ++k) {
              if (count == values.length) {
                return -1;
              }
              values[count++] = d * k * k;
            }
          }
        }
      }
    }
    return count;
  }

  private void search(final long[] values, final long lo, final long hi) {
    final int count = collect(values, lo, hi);
    if (count < 0) {
      // Split crowded intervals rather than growing the buffer.
      if (hi - lo == 1) {
        mTerms.add(hi);
        return;
      }
      final long mid = lo + (hi - lo) / 2;
      search(values, lo, mid);
      search(values, mid, hi);
    } else {
      Arrays.sort(values, 0, count);
      for (int k = 6; k < count; ++k) {
        if (values[k] == values[k - 6]) {
          mTerms.add(values[k]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mTerms.isEmpty()) {
      final long[] values = new long[1 << 22];
      do {
        final long hi = mLimit == 0 ? 1L << 40 : Math.multiplyExact(mLimit, 4);
        search(values, mLimit, hi);
        mLimit = hi;
      } while (mTerms.isEmpty());
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
