package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A174200 The sequence of numbers which, when entered on a standard telephone numeric keypad, produce the letters a thru z. Letters are accessed by one or more presses of a single key.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174200 extends FiniteSequence {

  /** Construct the sequence. */
  public A174200() {
    super(1, FINITE, new Z[0]);
    for (int key = 2; key <= 9; ++key) {
      final int letters = key == 7 || key == 9 ? 4 : 3;
      int presses = 0;
      for (int n = 0; n < letters; ++n) {
        presses = 10 * presses + key;
        add(Z.valueOf(presses));
      }
    }
  }
}
