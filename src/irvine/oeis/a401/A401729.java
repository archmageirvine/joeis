package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a342.A342002;

/**
 * A401729 Numbers k such that A342002(k) is a multiple of k, where A342002(k) = A342001(A276086(k)).
 * @author Gregory Morse
 */
public class A401729 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A401729() {
    this(false);
  }

  /**
   * Construct the sequence.
   * @param fixed require equality rather than divisibility
   */
  protected A401729(final boolean fixed) {
    super(1, 0, k -> k == 0 || (fixed ? numerator(k).equals(Z.valueOf(k)) : numerator(k).mod(k) == 0));
  }

  private static Z numerator(final long k) {
    if (k > Integer.MAX_VALUE) {
      return new A342002().a(k);
    }
    // A342002 is the numerator of Sum d_p/p over the nonzero primorial
    // digits. The denominators are distinct primes, so no reduction is needed.
    // For 32-bit indices their product is at most 29#.
    long num = 0;
    long den = 1;
    long n = k;
    for (int i = 1; n > 0; ++i) {
      final long p = Functions.PRIME.l(i);
      final long digit = n % p;
      if (digit != 0) {
        num = p * num + digit * den;
        den *= p;
      }
      n /= p;
    }
    return Z.valueOf(num);
  }
}
