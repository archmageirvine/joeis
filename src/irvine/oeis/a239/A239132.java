package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A239132 Pattern of word endings in the lines of a Sestina.
 * @author Georg Fischer, Gregory Morse
 */
public class A239132 extends FiniteSequence {

  /** Construct the sequence. */
  public A239132() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 6; ++k) {
      add(Z.valueOf(k));
    }
    for (int j = 0; j < 5; ++j) {
      for (int k = 0; k < 3; ++k) {
        add(a(6L * j + 6 - k));
        add(a(6L * j + 1 + k));
      }
    }
  }
}
