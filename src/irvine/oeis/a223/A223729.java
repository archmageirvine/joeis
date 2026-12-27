package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A223729 Numbers appearing in a theorem on the representation of numbers as sums of five non-vanishing squares.
 * @author Georg Fischer, Gregory Morse
 */
public class A223729 extends FiniteSequence {

  /** Construct the sequence. */
  public A223729() {
    super(1, FINITE, new Z[0]);
    // Grosswald, Theorem 2: the last exception to five positive squares is 33.
    long sums = 1;
    for (int i = 0; i < 5; ++i) {
      long next = 0;
      for (int k = 1; k * k <= 33; ++k) {
        next |= sums << (k * k);
      }
      sums = next;
    }
    for (int n = 6; n <= 33; ++n) {
      if ((sums & (1L << n)) == 0) {
        add(Z.valueOf(n - 5));
      }
    }
  }
}
