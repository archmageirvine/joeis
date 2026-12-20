package irvine.oeis.a376;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376166 Integers m whose decimal representation can be split into integers a,b,c such that the triangle with sides a,b,c has area sqrt(m).
 * @author Georg Fischer
 */
public class A376166 extends Sequence1 {

  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 100;

  private long value(final long t, final long low, final long high, final long base, final long place) {
    return Math.multiplyExact(t * t - low, high - t * t) - Math.multiplyExact(16, base + t * place);
  }

  private void search(final long a, final long b, final long base, final long place, final long min, final long max) {
    long left = Math.max(min, Math.abs(a - b) + 1);
    long right = Math.min(max, a + b - 1);
    if (left > right) {
      return;
    }
    // Heron's formula gives (t^2-low)(high-t^2) = 16(base+t*place).
    // Dividing the residual by t gives a strictly concave function
    // (low+high)t - t^3 - (low*high+16*base)/t - 16*place.
    final long low = (a - b) * (a - b);
    final long high = (a + b) * (a + b);
    long lo = left;
    long hi = right;
    while (lo < hi) {
      final long t = (lo + hi) / 2;
      // Test the sign of the derivative without forming low * high.
      if (2 * (2 * t * t - low - high) <= Math.floorDiv(-value(t, low, high, base, 0), t * t)) {
        lo = t + 1;
      } else {
        hi = t;
      }
    }
    // At least one integer adjacent to the maximum must be nonnegative.
    long peak = lo;
    if (value(peak, low, high, base, place) < 0) {
      if (--peak < left || value(peak, low, high, base, place) < 0) {
        return;
      }
    }
    hi = peak;
    while (left < hi) {
      final long mid = (left + hi) / 2;
      if (value(mid, low, high, base, place) < 0) {
        left = mid + 1;
      } else {
        hi = mid;
      }
    }
    lo = peak;
    while (lo < right) {
      final long mid = (lo + right + 1) / 2;
      if (value(mid, low, high, base, place) < 0) {
        right = mid - 1;
      } else {
        lo = mid;
      }
    }
    if (value(left, low, high, base, place) == 0) {
      mTerms.add(base + left * place);
    }
    if (value(right, low, high, base, place) == 0) {
      mTerms.add(base + right * place);
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 10);
      for (long x = 10; x <= mLimit / 100; x *= 10) {
        for (long y = 10; y <= mLimit / (10 * x); y *= 10) {
          // Enumerate the two shorter fields, keeping leading zeros
          // in the second and third fields via their place values.
          final long[] bounds = {x, y, mLimit / x / y};
          final long[] scale = {mLimit / x, bounds[2], 1};
          final long[] start = {x / 10, 1, 1};
          final int k = x >= y && x >= bounds[2] ? 0 : y >= bounds[2] ? 1 : 2;
          final int i = (k + 1) % 3;
          final int j = (k + 2) % 3;
          for (long a = start[i]; a < bounds[i]; ++a) {
            for (long b = start[j]; b < bounds[j]; ++b) {
              search(a, b, a * scale[i] + b * scale[j], scale[k], start[k], bounds[k] - 1);
            }
          }
        }
      }
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
