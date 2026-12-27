package irvine.oeis.a341;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A341660 Primes p such that p^2 - 1 has fewer than 32 divisors.
 * @author Georg Fischer, Gregory Morse
 */
public class A341660 extends FiniteSequence {

  private static int lowerBound(final long p, final int power, final int[] primes) {
    final long square = p * p;
    final long[] factors;
    switch (power) {
      case 2:
        factors = new long[] {p - 1, p + 1};
        break;
      case 4:
        factors = new long[] {p - 1, p + 1, square + 1};
        break;
      case 6:
        factors = new long[] {p - 1, p + 1, square + p + 1, square - p + 1};
        break;
      default:
        factors = new long[] {p - 1, p + 1, square + 1, square * square + 1};
        break;
    }
    int bound = 1;
    for (final int q : primes) {
      int e = 0;
      for (int k = 0; k < factors.length; ++k) {
        while (factors[k] % q == 0) {
          factors[k] /= q;
          ++e;
        }
      }
      bound *= e + 1;
    }
    // Remaining factors are pairwise coprime.
    for (final long f : factors) {
      if (f > 1) {
        bound *= 2;
      }
    }
    return bound;
  }

  /**
   * Construct the sequence.
   * @param power exponent (2, 4, 6 or 8)
   * @param limit exclusive divisor count bound
   */
  protected A341660(final int power, final int limit) {
    super(1, FINITE, new Z[0]);
    final int[] primes = power == 2 ? new int[] {2, 3} : new int[] {2, 3, power == 6 ? 7 : 5};
    // For p > 7 the selected primes divide p^power-1 to at least the exponents
    // b = (3,1), (4,1,1), (3,2,1), (5,1,1) respectively. The limit is the product
    // of (b+1) times 2 per cyclotomic factor. If r factors become 1 after stripping,
    // a hit requires product((e+1)/(b+1)) < 2^r, hence sum((e-b)/(b+1)) < 2^r-1.
    // Thus r >= 1, and the stripped part is < 512 * 64^(2^r-1) since q^(b+1) <= 64.
    // We have r <= 3: for power 8, p^4+1 has odd part coprime to 15; for power 6,
    // one of p^2 +/- p + 1 is coprime to 7, odd and divisible by at most one 3.
    // The r original factors have product >= (p-1)^d with d = 1, 2, 4 respectively,
    // so comparing with the stripped part gives p <= 32768 in all cases.
    final Fast prime = new Fast();
    for (long p = 2; p <= 32768; p = prime.nextPrime(p)) {
      if (lowerBound(p, power, primes) < limit && Functions.SIGMA0.i(Z.valueOf(p).pow(power).subtract(1)) < limit) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A341660() {
    this(2, 32);
  }
}
