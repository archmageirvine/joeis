package irvine.oeis.a376;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376296 The number of solutions x&lt;=y&lt;=z&lt;=w in Z/(n) of the equation x+y+z+w = x*y*z*w.
 * @author Gregory Morse
 */
public class A376296 extends Sequence1 {

  private static final int[] WEIGHTS = {1, 6, 3, 8, 6};
  private final Map<Integer, long[]> mCache = new HashMap<>();
  private int mN = 0;

  // Fixed points of the five cycle types of S4 modulo the prime power q.
  private long[] fixed(final int p, final int q) {
    final long[] counts = new long[5];
    for (long x = 0; x < q; ++x) {
      for (long y = 0; y < q; ++y) {
        final long a = x * y % q;
        // For a unit a, (az-1)(aw-1) = 1+a(x+y); otherwise each z determines w.
        long pairs = q;
        if (a % p != 0) {
          long t = (1 + a * (x + y)) % q;
          pairs = q - q / p;
          if (t == 0) {
            pairs += q / p;
            t = q;
          }
          while (t % p == 0) {
            pairs += q - q / p;
            t /= p;
          }
        }
        counts[0] = Math.addExact(counts[0], pairs);
        if (x == y) {
          counts[1] += pairs;
        }
        if ((a * a - 2 * (x + y)) % q == 0) {
          ++counts[2];
        }
        if ((a * x % q * x - 3 * x - y) % q == 0) {
          ++counts[3];
          if (x == y) {
            ++counts[4];
          }
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    final Z[] counts = {Z.ONE, Z.ONE, Z.ONE, Z.ONE, Z.ONE};
    for (final Z p : fs.toZArray()) {
      final int q = p.pow(fs.getExponent(p)).intValueExact();
      final long[] local = mCache.computeIfAbsent(q, k -> fixed(p.intValueExact(), k));
      for (int i = 0; i < counts.length; ++i) {
        counts[i] = counts[i].multiply(local[i]);
      }
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < counts.length; ++i) {
      sum = sum.add(counts[i].multiply(WEIGHTS[i]));
    }
    return sum.divide(24);
  }
}
