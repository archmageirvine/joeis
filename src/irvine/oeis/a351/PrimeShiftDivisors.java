package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Unitary parts of sigma(n) selected by their exponents in the prime shift.
 * @author Gregory Morse
 */
public final class PrimeShiftDivisors {

  /** Part selected from the full prime powers of sigma(n). */
  public enum Part {
    /** Primes also present in the shift. */
    SHARED,
    /** Shared primes whose exponent is at least the shifted exponent. */
    SUFFICIENT,
    /** Primes not present in the shift. */
    COPRIME,
    /** Full powers not in the sufficient part. */
    REMAINDER,
    /** Shared primes whose exponent is smaller than the shifted exponent. */
    INSUFFICIENT
  }

  private static final Fast PRIMES = new Fast();

  private PrimeShiftDivisors() {
  }

  private static boolean accepts(final Part part, final int shifted, final int exponent) {
    switch (part) {
      case SHARED:
        return shifted > 0;
      case SUFFICIENT:
        return shifted > 0 && exponent >= shifted;
      case COPRIME:
        return shifted == 0;
      case REMAINDER:
        return shifted == 0 || exponent < shifted;
      case INSUFFICIENT:
        return shifted > exponent;
      default:
        throw new UnsupportedOperationException();
    }
  }

  /**
   * Evaluate a selected unitary part.
   * @param n positive input
   * @param part selected part of sigma(n)
   * @return product of the selected prime powers
   */
  public static Z product(final Z n, final Part part) {
    final FactorSequence fs = Jaguar.factor(Functions.SIGMA1.z(n));
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int exponent = fs.getExponent(p);
      // The shifted exponent at p is the exponent at its predecessor
      // prime in n; 2 has no predecessor and cannot occur in the shift.
      final int shifted = Z.TWO.equals(p) ? 0 : Functions.VALUATION.i(n, PRIMES.prevPrime(p));
      if (accepts(part, shifted, exponent)) {
        result = result.multiply(p.pow(exponent));
      }
    }
    return result;
  }

  /**
   * Test whether the coprime part of sigma(n) is a unitary divisor of n.
   * @param n positive input
   * @return true for a unitary divisor
   */
  public static boolean unitary(final Z n) {
    final Z d = product(n, Part.COPRIME);
    final Z[] qr = n.divideAndRemainder(d);
    return qr[1].isZero() && d.gcd(qr[0]).isOne();
  }
}
