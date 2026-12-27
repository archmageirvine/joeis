package irvine.oeis.a002;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A002267 The 15 supersingular primes: primes dividing order of Monster simple group.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002267 extends FiniteSequence {

  private static boolean genusZero(final long p) {
    if (p <= 3) {
      return true;
    }
    final long genus = (p + 1 - (p % 4 == 1 ? 6 : 0) - (p % 3 == 1 ? 8 : 0)) / 12;
    // Riemann-Hurwitz for the Fricke involution.
    final long fixed = LongUtils.classNumber(-4 * p) + (p % 4 == 3 ? LongUtils.classNumber(-p) : 0);
    return fixed == 2 * genus + 2;
  }

  /** Construct the sequence. */
  public A002267() {
    super(1, FINITE, new Z[0]);
    // Ogg's genus-zero criterion for X_0(p)^+, and bound p <= 71.
    for (long p = 2; p <= 71; ++p) {
      if (Z.valueOf(p).isPrime() && genusZero(p)) {
        add(Z.valueOf(p));
      }
    }
  }
}
