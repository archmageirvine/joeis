package irvine.oeis.a218;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.a099.A099304;

/**
 * A218011 Numbers k for which k' = x'*y', where x&gt;0, y&gt;0, k = x + y and k', x', y' are the arithmetic derivatives of k, x, y.
 * @author Gregory Morse
 */
public class A218011 extends A099304 {

  private final Map<Long, List<Integer>> mPositions = new HashMap<>();
  private int mN = 0;

  private boolean accept(final long d) {
    // At least one summand has derivative >= sqrt(d), and a prime
    // summand need never be tried here since d > 1.
    for (long k = 1; k <= d / k; ++k) {
      if (d % k == 0) {
        final List<Integer> positions = mPositions.get(d / k);
        if (positions != null) {
          for (final int i : positions) {
            if (derivative(mN - i) == k) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      final long d = derivative(++mN);
      if (d == 1) {
        // An odd prime can only be the sum of two primes if one is 2.
        if (mN > 3 && derivative(mN - 2) == 1) {
          return Z.valueOf(mN);
        }
      } else if (d > 1) {
        mPositions.computeIfAbsent(d, k -> new ArrayList<>()).add(mN);
        if (accept(d)) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
