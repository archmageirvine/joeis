package irvine.oeis.a074;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000793;

/**
 * A074064 Number of cycle types of degree-n permutations having the maximum possible order.
 * @author Sean A. Irvine
 */
public class A074064 extends A000793 {

  // A permutation of order m needs at least the sum of the maximal
  // prime powers of m letters. Choose at most one power of each prime.
  private static Z maxOrder(final int n) {
    final Z[] best = new Z[n + 1];
    Arrays.fill(best, Z.ONE);
    final Fast primes = new Fast();
    for (long p = 2; p <= n; p = primes.nextPrime(p)) {
      for (int j = n; j >= p; --j) {
        for (long q = p; q <= j; q *= p) {
          best[j] = best[j].max(best[j - (int) q].multiply(q));
        }
      }
    }
    return best[n];
  }

  private Z count(final int n, final int limit, final Z lcm, final List<Integer> powers, final boolean[] allowed) {
    int least = 2;
    int needed = 0;
    for (final int q : powers) {
      if (lcm.mod(q) != 0) {
        needed += q;
        least = Math.max(least, q);
      }
    }
    if (needed > n) {
      return Z.ZERO;
    }
    // If the order has been reached, the remaining letters may all be fixed.
    Z sum = needed == 0 ? Z.ONE : Z.ZERO;
    for (int k = Math.min(n, limit); k >= least; --k) {
      if (allowed[k]) {
        sum = sum.add(count(n - k, k, Functions.LCM.z(lcm, Z.valueOf(k)), powers, allowed));
      }
    }
    return sum;
  }

  @Override
  public Z a(final long index) {
    final int n = Math.toIntExact(index);
    final Z order = maxOrder(n);
    final boolean[] allowed = new boolean[n + 1];
    final List<Integer> powers = new ArrayList<>();
    final Fast primes = new Fast();
    for (int k = 2; k <= n; ++k) {
      allowed[k] = order.mod(k) == 0;
      if (allowed[k] && primes.isPrime(k)) {
        int q = k;
        while (q <= n / k && order.mod(q * k) == 0) {
          q *= k;
        }
        powers.add(q);
      }
    }
    return count(n, n, Z.ONE, powers, allowed);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
