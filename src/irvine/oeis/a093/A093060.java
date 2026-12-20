package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000928;

/**
 * A093060 a(n) = smallest m such that numerator of Bernoulli(2m) is divisible by the first n irregular primes.
 * @author Georg Fischer
 */
public class A093060 extends LambdaSequence {

  /** Construct the sequence. */
  public A093060() {
    super(1, n -> {
      final A000928 irregular = new A000928();
      final long[] primes = new long[Math.toIntExact(n)];
      for (int j = 0; j < primes.length; ++j) {
        primes[j] = irregular.next().longValueExact();
      }
      outer:
      for (long m = 1; ; ++m) {
        for (final long p : primes) {
          // Von Staudt-Clausen excludes residue 0. Otherwise apply
          // Kummer's congruence to B(2m)/(2m) modulo p.
          final long r = 2 * (m % ((p - 1) / 2));
          if (r == 0 || m % p != 0 && Functions.BERNOULLI.q(r).num().mod(p) != 0) {
            continue outer;
          }
        }
        return Z.valueOf(m);
      }
    });
  }
}
