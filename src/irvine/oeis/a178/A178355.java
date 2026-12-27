package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A178355 Fibonacci numbers with digits increased by 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178355 extends FiniteSequence {

  private static boolean is(long n, final int step) {
    while (n >= 10) {
      if (n % 10 - n / 10 % 10 != step) {
        return false;
      }
      n /= 10;
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param step digit difference
   */
  protected A178355(final int step) {
    super(1, FINITE, Z.ZERO);
    // Strict monotonicity permits at most ten digits.
    for (int k = 2; ; ++k) {
      final long f = Functions.FIBONACCI.l(k);
      if (f >= 10000000000L) {
        break;
      }
      if (is(f, step)) {
        add(Z.valueOf(f));
      }
    }
  }

  /** Construct the sequence. */
  public A178355() {
    this(1);
  }
}
