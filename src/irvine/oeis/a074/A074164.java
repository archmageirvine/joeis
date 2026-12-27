package irvine.oeis.a074;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A074164 Smallest k such that R(k) &gt; n*k, where R(k) is the digit reversal of k (A004086) (the reversal of 10 is taken to be 01 = 1, etc.).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A074164 extends FiniteSequence {

  protected A074164(final boolean strict) {
    super(1, FINITE, new Z[0]);
    long k = 1;
    // Reversal cannot increase the number of digits.
    for (int n = 1; n <= 9; ++n) {
      while (Functions.REVERSE.l(k) < n * k + (strict ? 1 : 0)) {
        ++k;
      }
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A074164() {
    this(true);
  }
}
