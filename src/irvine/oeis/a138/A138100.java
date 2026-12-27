package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a137.A137583;

/**
 * A138100 The atomic numbers read along the odd-indexed rows of the Janet table of the elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138100 extends FiniteSequence {

  /** Construct the sequence. */
  public A138100() {
    super(1, FINITE, new Z[0]);
    final A137583 lengths = new A137583();
    int z = 0;
    for (int n = 1; n <= 8; ++n) {
      final int length = lengths.next().intValue();
      if ((n & 1) == 1) {
        for (int k = 1; k <= length; ++k) {
          add(Z.valueOf(z + k));
        }
      }
      z += length;
    }
  }
}
