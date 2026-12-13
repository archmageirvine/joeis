package irvine.oeis.a133;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a115.A115627;

/**
 * A133924 a(n) = number of exponents occurring only once each in the prime factorization of n!.
 * @author Gregory Morse
 */
public class A133924 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  private static Z unique(final long n) {
    final Map<Long, Integer> counts = new HashMap<>();
    for (long p = 2; p <= n; p = PRIME.nextPrime(p)) {
      counts.merge(A115627.valuation(n, p), 1, Integer::sum);
    }
    return Z.valueOf(counts.values().stream().filter(c -> c == 1).count());
  }

  /** Construct the sequence. */
  public A133924() {
    super(0, A133924::unique);
  }
}
