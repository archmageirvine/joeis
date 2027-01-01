package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A331383 Number of integer partitions of n whose sum of primes of parts is equal to their product of parts.
 * @author Gregory Morse
 */
public class A331383 extends Sequence1 {

  private int mN = 0;

  private Z count(final int n, final int max, final Z product, final Z sum, final Z[] primes) {
    // All remaining parts can be ones.
    Z res = product.equals(sum.add(2L * n)) ? Z.ONE : Z.ZERO;
    if (product.compareTo(sum.add(primes[max].multiply(n))) <= 0) {
      for (int k = 2; k <= max && k <= n; ++k) {
        res = res.add(count(n - k, k, product.multiply(k), sum.add(primes[k]), primes));
      }
    }
    return res;
  }

  @Override
  public Z next() {
    ++mN;
    final Z[] primes = new Z[mN + 1];
    for (int k = 1; k <= mN; ++k) {
      primes[k] = Functions.PRIME.z(k);
    }
    return count(mN, mN, Z.ONE, Z.ZERO, primes);
  }
}
