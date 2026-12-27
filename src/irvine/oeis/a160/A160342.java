package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A160342 Smallest near-repdigit prime with digit n occurring n times, or 0 if no such prime exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A160342 extends FiniteSequence {

  private static long extremum(final int repeated, final int other, final int copies, final boolean largest, final long best) {
    long result = best;
    for (int i = 0; i <= copies; ++i) {
      long value = 0;
      for (int k = 0; k <= copies; ++k) {
        value = 10 * value + (k == i ? other : repeated);
      }
      if (Functions.DIGIT_LENGTH.i(value) == copies + 1 && (result == 0 || (largest ? value > result : value < result)) && Z.valueOf(value).isPrime()) {
        result = value;
      }
    }
    return result;
  }

  /**
   * Construct the sequence.
   * @param largest whether to return the largest prime
   */
  protected A160342(final boolean largest) {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      long result = 0;
      for (int d = 0; d < 10; ++d) {
        if (d != n) {
          // A160342 requires a repeated digit; A160369 specifies n+1 digits.
          result = n == 1 && !largest ? extremum(d, n, 2, false, result) : extremum(n, d, n, largest, result);
        }
      }
      add(Z.valueOf(result));
    }
  }

  /** Construct the sequence. */
  public A160342() {
    this(false);
  }
}
