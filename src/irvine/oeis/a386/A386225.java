package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A386225 Numbers x such that there exist four integers 0&lt;x&lt;=y, z&gt;0, t&gt;0 and w&gt;0 such that sigma(x)^4 = sigma(y)^4 = x^4 + y^4 + z^4 + t^4 + w^4.
 * @author Georg Fischer
 */
public class A386225 extends Sequence1 {

  private int mX = 0;

  private static boolean isSum(final long[] powers, final long target) {
    // Look for z <= t <= w by moving the two ends of the interval for t and w.
    for (int z = 1; powers[z] <= target / 3; ++z) {
      int t = z;
      int w = powers.length - 1;
      while (t <= w) {
        final long diff = target - powers[z] - powers[t];
        if (diff == powers[w]) {
          return true;
        }
        if (diff < powers[w]) {
          --w;
        } else {
          ++t;
        }
      }
    }
    return false;
  }

  private static boolean is(final int x) {
    final int s = Functions.SIGMA1.z(x).intValueExact();
    final long[] powers = new long[s + 1];
    for (long k = 1; k <= s; ++k) {
      powers[(int) k] = Math.multiplyExact(k * k, k * k);
    }
    final long limit = powers[s] - powers[x];
    for (int y = x; powers[y] < limit; ++y) {
      if (Functions.SIGMA1.l(y) == s && isSum(powers, limit - powers[y])) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (!is(++mX)) {
      // Continue.
    }
    return Z.valueOf(mX);
  }
}
