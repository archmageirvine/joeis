package irvine.oeis.a373;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373736 a(n) = largest nondivisor k &lt; n such that A007947(k) | n, or 0 if k does not exist.
 * @author Gregory Morse
 */
public class A373736 extends LambdaSequence {

  private static long largest(final long n, final Z[] primes, final int i, final long k) {
    long best = n % k == 0 ? 0 : k;
    for (int j = i; j < primes.length; ++j) {
      final long p = primes[j].longValueExact();
      if (p <= n / k) {
        best = Math.max(best, largest(n, primes, j, k * p));
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A373736() {
    super(1, n -> Z.valueOf(largest(n, Jaguar.factor(n).toZArray(), 0, 1)));
  }
}
