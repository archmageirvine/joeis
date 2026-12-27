package irvine.oeis.a144;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A144046 Numbers k such that |k! - 107| and |k! + 107| are prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A144046 extends FiniteSequence {

  // Screen both candidates before the more expensive primality tests.
  private static boolean composite(final Fast primes, final Z f, final int k, final int p) {
    for (long q = primes.nextPrime(k); q < 20000; q = primes.nextPrime(q)) {
      final long r = f.mod(q);
      if ((r + p) % q == 0 || (r - p) % q == 0) {
        return true;
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param p prime distance from the factorial
   */
  protected A144046(final int p) {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    // For k >= p, k! + p is composite.
    for (int k = 1; k < p; ++k) {
      final Z f = Functions.FACTORIAL.z(k);
      if (k >= 8 && composite(primes, f, k, p)) {
        continue;
      }
      if (f.add(p).isProbablePrime() && f.subtract(p).abs().isProbablePrime()) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A144046() {
    this(107);
  }
}
