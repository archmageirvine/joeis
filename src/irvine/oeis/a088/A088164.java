package irvine.oeis.a088;

import irvine.math.LongUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A088164 Wolstenholme primes: primes p such that binomial(2p-1,p-1) == 1 (mod p^4).
 * @author Georg Fischer
 */
public class A088164 extends FilterSequence {

  private static boolean is(final long p) {
    if (p < 11) {
      return false;
    }
    // McIntosh, On the converse of Wolstenholme's theorem, p. 386.
    // Accumulate the sum of reciprocal cubes as a fraction modulo p.
    long num = 0;
    long den = 1;
    for (long k = p / 6 + 1; k <= p / 4; ++k) {
      if (p <= Integer.MAX_VALUE) {
        final long cube = k < 1L << 21 ? k * k * k % p : k * k % p * k % p;
        num = (num * cube + den) % p;
        den = den * cube % p;
      } else {
        final long cube = LongUtils.modMultiply(LongUtils.modMultiply(k, k, p), k, p);
        num = LongUtils.modAdd(LongUtils.modMultiply(num, cube, p), den, p);
        den = LongUtils.modMultiply(den, cube, p);
      }
    }
    return num == 0;
  }

  /** Construct the sequence. */
  public A088164() {
    super(1, new A000040(), p -> is(p.longValueExact()));
  }
}
