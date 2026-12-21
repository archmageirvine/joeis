package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Denominators selected by the digits of their reciprocals, ignoring
 * leading and trailing zeros.
 * @author Gregory Morse
 */
public class ReciprocalDigitSequence extends Sequence1 {

  private final int mAllowed;
  private final int mRequired;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param allowed mask of allowed decimal digits
   * @param required mask of required decimal digits
   */
  public ReciprocalDigitSequence(final int allowed, final int required) {
    mAllowed = allowed;
    mRequired = required;
  }

  // Return the digit mask, or minus the distance to the next candidate.
  private static long scan(final long n, final int allowed) {
    if (n <= 0 || n > Long.MAX_VALUE / 10) {
      throw new ArithmeticException();
    }
    if (n == 1) {
      return (allowed & 2) == 0 ? -1 : 2;
    }
    long r = 1;
    while (r < (n + 9) / 10) {
      r *= 10;
    }
    long prefix = 0;
    int mask = 0;
    long saved = r;
    long block = 1;
    long steps = 0;
    do {
      r *= 10;
      final long digit = r / n;
      r %= n;
      if (prefix < n) {
        prefix = 10 * prefix + digit;
      }
      mask |= 1 << digit;
      if ((mask & allowed) != mask) {
        // 10^k = n * prefix + r. Smaller increases than r / prefix
        // retain the forbidden prefix. Recheck equality for terminating decimals.
        return -1 - Math.max(0, r - 1) / prefix;
      }
      if (r == 0 || r == saved) {
        return mask;
      }
      // Detect a recurring remainder without storing the repetend.
      if (++steps == block) {
        saved = r;
        block *= 2;
        steps = 0;
      }
    } while (true);
  }

  /**
   * Return the mask of digits occurring in the reciprocal.
   * @param n positive denominator
   * @return digit mask
   */
  public static int digits(final long n) {
    return (int) scan(n, 1023);
  }

  @Override
  public Z next() {
    ++mN;
    while (true) {
      final long mask = scan(mN, mAllowed);
      if (mask >= 0 && (mask & mRequired) == mRequired) {
        return Z.valueOf(mN);
      }
      mN += mask < 0 ? -mask : 1;
    }
  }
}
