package irvine.oeis.a218;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A218402 Numbers k such that the k-th triangular number contains only digits {0,7,9}.
 * @author Georg Fischer
 */
public class A218402 extends Sequence1 {

  private static final int[] DIGITS = {0, 7, 9};
  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mDigits = 0;

  private static boolean allowed(long v) {
    while (v != 0) {
      final long d = v % 10;
      if (d != 0 && d != 7 && d != 9) {
        return false;
      }
      v /= 10;
    }
    return true;
  }

  private void check(final Z k) {
    if (k.multiply(k.add(1)).divide2().toString().matches("[079]+")) {
      mPending.add(k);
    }
  }

  private void search(final Z r, final Z b, final int remaining) {
    for (int j = remaining == 1 ? 1 : 0; j < 10; ++j) {
      final Z k = b.multiply(2L * j).add(r);
      if (remaining == 1) {
        check(k);
      } else if (allowed(k.multiply(k.add(1)).divide2().divide(b).mod(10))) {
        search(k, b.multiply(10), remaining - 1);
      }
    }
  }

  // The low digits of T(r) modulo b are already admissible. For k = r + 2bj,
  // floor(T(k)/b) = h + j(2r+1) + 2bj^2, where h = floor(T(r)/b).
  private void search(final long r, final long b, final long h, final int remaining) {
    final long slope = 2 * r + 1;
    // The slope is 1 or -1 mod 10, since T(r) ends in 0.
    final int sign = slope % 10 == 1 ? 1 : -1;
    for (final int digit : DIGITS) {
      final int j = (10 + sign * (digit - (int) (h % 10))) % 10;
      if (remaining == 1 && j == 0) {
        continue; // Already covered by the preceding block
      }
      // At 10^17 and 10^18 keep only a residue to avoid overflow. Even
      // after one division by 10 the lowest 16 digits are still exact.
      final long v = b < 100000000000000000L
        ? h + j * (slope + 2 * b * j)
        : h + j * (slope % 100000000000000000L);
      if (remaining == 1) {
        if (allowed(v % 10000000000000000L)) {
          check(Z.valueOf(b).multiply(2L * j).add(r));
        }
      } else if (b == 1000000000000000000L) {
        search(Z.valueOf(b).multiply(2L * j).add(r), Z.TEN.pow(19), remaining - 1);
      } else {
        search(r + 2 * b * j, 10 * b, v / 10, remaining - 1);
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      ++mDigits;
      for (long r = 0; r < 20; ++r) {
        final long t = r * (r + 1) / 2;
        if (mDigits == 1) {
          if (r != 0 && allowed(t)) {
            mPending.add(Z.valueOf(r));
          }
        } else if (allowed(t % 10)) {
          search(r, 10, t / 10, mDigits - 1);
        }
      }
    }
    return mPending.pollFirst();
  }
}
