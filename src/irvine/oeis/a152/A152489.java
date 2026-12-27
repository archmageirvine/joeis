package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A152489 Finite rectangular array (24x4) used in A152490.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A152489 extends FiniteSequence {

  /** Construct the sequence. */
  public A152489() {
    super(1, FINITE, new Z[0]);
    for (int i = 0; i < 2; ++i) {
      for (int j = 0; j < 3; ++j) {
        for (int k = 0; k < 4; ++k) {
          add(Z.ZERO);
          add(Z.valueOf(i));
          add(Z.valueOf(j));
          add(Z.valueOf(k));
        }
      }
    }
  }
}
