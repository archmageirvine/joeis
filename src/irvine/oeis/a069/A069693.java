package irvine.oeis.a069;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A069693 Triangular numbers with either no internal digits or all internal digits are 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A069693 extends FiniteSequence {

  // Alekseyev's integral point calculation (A069693) bounds the
  // triangular numbers for these internal digits by seven digits.
  protected A069693(final int digit) {
    super(1, FINITE, new Z[0]);
    for (int k = 1, t = 0; t < 10000000; t += k++) {
      int m = t / 10;
      while (m >= 10 && m % 10 == digit) {
        m /= 10;
      }
      if (m < 10) {
        add(Z.valueOf(t));
      }
    }
  }

  /** Construct the sequence. */
  public A069693() {
    this(0);
  }
}
