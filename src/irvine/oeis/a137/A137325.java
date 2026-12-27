package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A137325 Number of terms in the Janet periodic table of the elements 32 columns: ordered 14 2's, 10 4's, 6 6's, 2 8's.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A137325 extends FiniteSequence {

  /** Construct the sequence. */
  public A137325() {
    super(1, FINITE, new Z[0]);
    // Each orbital block has two more occupied rows than the one to its left.
    for (int k = 3; k >= 0; --k) {
      for (int j = 0; j < 2 * (2 * k + 1); ++j) {
        add(Z.valueOf(8 - 2L * k));
      }
    }
  }
}
