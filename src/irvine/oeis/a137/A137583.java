package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A137583 Number of elements in the n-th period of the Janet periodic table of elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A137583 extends FiniteSequence {

  /** Construct the sequence. */
  public A137583() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 8; ++n) {
      final int k = (n + 1) / 2;
      add(Z.valueOf(2L * k * k));
    }
  }
}
