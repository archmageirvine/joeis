package irvine.oeis.a227;

import java.time.Month;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A227410 Palindromic prime numbers representing a date in "condensed American notation" MMDDYY.
 * @author Georg Fischer, Gregory Morse
 */
public class A227410 extends FiniteSequence {

  A227410(final boolean monthFirst) {
    super(1, FINITE, new Z[0]);
    // Six-digit palindromes are divisible by 11, and the year must be odd.
    for (int k = 1; k < 10; ++k) {
      for (int j = 1; j <= 31; ++j) {
        final int month = monthFirst ? k : j;
        final int day = monthFirst ? j : k;
        if (month <= 12 && day <= Month.of(month).length(false)) {
          final int n = 10001 * k + 100 * j + 10 * (j / 10);
          if (Z.valueOf(n).isProbablePrime()) {
            add(Z.valueOf(n));
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A227410() {
    this(true);
  }
}
