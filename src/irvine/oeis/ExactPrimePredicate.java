package irvine.oeis;

import irvine.math.z.Z;

/**
 * Deterministic primality, with trial division outside the fast test's range.
 * @author Gregory Morse
 */
public final class ExactPrimePredicate {

  private ExactPrimePredicate() { }

  static boolean byTrialDivision(final Z n) {
    if (n.compareTo(Z.TWO) <= 0) {
      return Z.TWO.equals(n);
    }
    if (n.isEven()) {
      return false;
    }
    final Z limit = n.sqrt();
    for (Z divisor = Z.THREE; divisor.compareTo(limit) <= 0; divisor = divisor.add(2)) {
      if (n.mod(divisor).isZero()) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test primality, using a finite exact fallback when necessary.
   * @param n number to test
   * @return whether n is prime
   */
  public static boolean is(final Z n) {
    if (n.compareTo(Z.TWO) < 0) {
      return false;
    }
    try {
      return n.isPrime();
    } catch (final ArithmeticException e) {
      return byTrialDivision(n);
    }
  }
}
