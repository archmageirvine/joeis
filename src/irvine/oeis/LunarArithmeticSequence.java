package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Lunar arithmetic in a variable base, using maximum for digit sums and minimum for digit products.
 * @author Gregory Morse
 */
public class LunarArithmeticSequence extends AbstractSequence {

  /** Operation to apply. */
  public enum Operation {
    /** Lunar square of n. */
    SQUARE,
    /** Lunar sum of 0 through n. */
    SUM,
    /** Lunar primes in increasing order. */
    PRIMES
  }

  private final int mBase;
  private final int mOutput;
  private final Operation mOperation;
  private long mN;

  /**
   * Construct the sequence.
   * @param base lunar arithmetic base (2 through 10)
   * @param digits report the base digits as decimal digits
   * @param operation which lunar operation to perform
   */
  protected LunarArithmeticSequence(final int base, final boolean digits, final Operation operation) {
    super(operation == Operation.PRIMES ? 1 : 0);
    mBase = base;
    mOutput = digits ? 10 : base;
    mOperation = operation;
    mN = operation == Operation.PRIMES ? base - 1 : -1;
  }

  private static String multiply(final String a, final String b) {
    final char[] p = new char[a.length() + b.length() - 1];
    Arrays.fill(p, '0');
    for (int i = 0; i < a.length(); ++i) {
      for (int j = 0; j < b.length(); ++j) {
        p[i + j] = (char) Math.max(p[i + j], Math.min(a.charAt(i), b.charAt(j)));
      }
    }
    return new String(p);
  }

  private boolean isPrime(final String n) {
    final char unit = (char) ('0' + mBase - 1);
    if (n.indexOf(unit) < 0) {
      return false; // Then the largest digit is itself a nonunit factor.
    }
    // Both factors must use the largest digit, so any one-digit factor is the unit.
    final int len = n.length();
    for (int k = 2; 2 * k <= len + 1; ++k) {
      final int j = len + 1 - k;
      final long startA = Z.valueOf(mBase).pow(k - 1).longValueExact();
      final long endA = startA * mBase;
      final long startB = Z.valueOf(mBase).pow(j - 1).longValueExact();
      final long endB = startB * mBase;
      for (long a = startA; a < endA; ++a) {
        final String s = Long.toString(a, mBase);
        if (s.indexOf(unit) >= 0) {
          for (long b = k == j ? a : startB; b < endB; ++b) {
            final String t = Long.toString(b, mBase);
            if (t.indexOf(unit) >= 0 && multiply(s, t).equals(n)) {
              return false;
            }
          }
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    String digits = Long.toString(++mN, mBase);
    switch (mOperation) {
      case SQUARE:
        return new Z(multiply(digits, digits), mOutput);
      case SUM:
        // Every position below the leading one attains the largest digit at some k < n.
        return new Z(digits.substring(0, 1)
          + Character.toString((char) ('0' + mBase - 1)).repeat(digits.length() - 1), mOutput);
      case PRIMES:
        while (!isPrime(digits)) {
          digits = Long.toString(++mN, mBase);
        }
        return new Z(digits, mOutput);
      default:
        throw new UnsupportedOperationException();
    }
  }
}
