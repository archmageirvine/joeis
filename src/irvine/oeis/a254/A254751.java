package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.prime.TruncatablePrimes;

/**
 * A254751 Numbers such that, in base 10, all their proper prefixes and suffixes represent primes.
 * @author Georg Fischer, Gregory Morse
 */
public class A254751 extends FiniteSequence {

  A254751(final int base, final boolean compositesOnly) {
    super(1, FINITE, new Z[0]);
    final TruncatablePrimes prefixes = new TruncatablePrimes(base, false, TruncatablePrimes.Output.VALUES);
    for (final Z prefix : prefixes.getInitTerms()) {
      for (int d = 2; d < base; ++d) {
        final Z n = prefix.multiply(base).add(d);
        if (primeSuffixes(n, base) && (!compositesOnly || !n.isPrime())) {
          add(n);
        }
      }
    }
  }

  private static boolean primeSuffixes(final Z n, final int base) {
    for (Z power = Z.valueOf(base); power.compareTo(n) <= 0; power = power.multiply(base)) {
      if (!n.mod(power).isPrime()) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A254751() {
    this(10, false);
  }
}
