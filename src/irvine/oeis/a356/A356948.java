package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A356948 Sequence of scores adding to maximum break in snooker.
 * @author Georg Fischer, Gregory Morse
 */
public class A356948 extends FiniteSequence {

  /** Construct the sequence. */
  public A356948() {
    super(1, FINITE, new Z[0]);
    for (int reds = 0; reds < 15; ++reds) {
      add(Z.ONE);
      add(Z.SEVEN);
    }
    for (int colour = 2; colour <= 7; ++colour) {
      add(Z.valueOf(colour));
    }
  }
}
