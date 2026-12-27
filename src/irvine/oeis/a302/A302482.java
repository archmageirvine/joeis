package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A302482 Elementary automaton rules that include every possible substring of length 3 in an output.
 * @author Georg Fischer, Gregory Morse
 */
public class A302482 extends FiniteSequence {

  /** Construct the sequence. */
  public A302482() {
    super(1, FINITE, new Z[0]);
    for (int rule = 0; rule < 256; ++rule) {
      int seen = 0;
      for (int word = 0; word < 32; ++word) {
        int output = 0;
        for (int k = 0; k < 3; ++k) {
          output = 2 * output + ((rule >> ((word >> k) & 7)) & 1);
        }
        seen |= 1 << output;
      }
      if (seen == 255) {
        add(Z.valueOf(rule));
      }
    }
  }
}
