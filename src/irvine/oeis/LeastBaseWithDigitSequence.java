package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Least base in which the representation of the index contains a specified digit.
 * @author Gregory Morse
 */
public class LeastBaseWithDigitSequence extends LambdaSequence {

  /**
   * Constructs the sequence, returning zero if no base is possible.
   * @param offset sequence offset
   * @param digit required digit
   */
  public LeastBaseWithDigitSequence(final int offset, final int digit) {
    super(offset, n -> Z.valueOf(leastBase(n, digit)));
  }

  private static long leastBase(final long n, final int digit) {
    if (n < digit) {
      return 0;
    }
    if (n == digit) {
      return Math.max(2, n + 1);
    }
    final long min = Math.max(2, digit + 1);
    final long root = Functions.SQRT.l(n);
    for (long b = min; b <= root; ++b) {
      long s = n;
      while (s != 0) {
        if (s % b == digit) {
          return b;
        }
        s /= b;
      }
    }
    // Above sqrt(n), only two digits are possible. Check the leading
    // digit by division and the trailing digit by scanning quotients.
    final long lo = Math.max(min, root + 1);
    long best = 0;
    if (digit > 0) {
      final long b = Math.max(lo, n / (digit + 1) + 1);
      if (n / b == digit) {
        best = b;
      }
    }
    final long m = n - digit;
    for (long q = m / lo; q > 0; --q) {
      if (m % q == 0) {
        final long b = m / q;
        return best == 0 ? b : Math.min(best, b);
      }
    }
    return best;
  }
}
