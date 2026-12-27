package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A122470 Two digit numbers generated from the set {2,3,4}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A122470 extends FiniteSequence {

  /** Construct the sequence. */
  public A122470() {
    super(1, FINITE, new Z[0]);
    for (int i = 2; i <= 4; ++i) {
      for (int j = 2; j <= 4; ++j) {
        if (j != i) {
          add(Z.valueOf(10L * i + j));
        }
      }
    }
  }
}
