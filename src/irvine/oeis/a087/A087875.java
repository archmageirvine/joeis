package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087875 a(n) = pi(n-pi(n-1)) + a(n - a(n-2)), where pi(x) = number of primes &lt;= x.
 * @author Sean A. Irvine
 */
public class A087875 extends CachedSequence {

  /** Construct the sequence. */
  public A087875() {
    super(1, Long.class, (self, n) -> {
      if (n <= 2) {
        return Z.ONE;
      }
      return Functions.PRIME_PI.z(n - Functions.PRIME_PI.l(n - 1)).add(self.a(n - self.a(n - 2).longValueExact()));
    });
  }
}
