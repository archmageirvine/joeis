package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A138718 Group number of the elements of the n-th column of the periodic table of the elements with 18 columns.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138718 extends FiniteSequence {

  /** Construct the sequence. */
  public A138718() {
    super(1, FINITE, new Z[0]);
    // In the old notation columns 8, 9 and 10 are all group VIII.
    for (int k = 1; k <= 18; ++k) {
      add(Z.valueOf(k <= 10 ? Math.min(k, 8) : k - 10));
    }
  }
}
