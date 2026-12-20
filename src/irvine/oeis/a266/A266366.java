package irvine.oeis.a266;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A266366 Least k such that prime(n) is the smallest odd prime factor of C(2k,k).
 * @author Georg Fischer
 */
public class A266366 extends LambdaSequence {

  // By Kummer, adding k to itself in base p must produce a carry.
  private static boolean divides(long k, final long p) {
    while (k > 0) {
      if (k % p > p / 2) {
        return true;
      }
      k /= p;
    }
    return false;
  }

  /** Construct the sequence. */
  public A266366() {
    super(2, n -> {
      final long q = Functions.PRIME.l(n);
      final Fast primes = new Fast();
      outer:
      for (long k = 2; ; ++k) {
        if (divides(k, q)) {
          for (long p = 3; p < q; p = primes.nextPrime(p)) {
            if (divides(k, p)) {
              continue outer;
            }
          }
          return Z.valueOf(k);
        }
      }
    });
  }
}
