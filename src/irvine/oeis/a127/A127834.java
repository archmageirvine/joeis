package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A127834 Numbers whose 8-bit binary representation, when rotated by up to one bit, contains every 3-bit binary representation for the numbers 0 through 7. When this binary representation, with two bits from one end concatenated to the other, is given as input to an elementary cellular automaton, the first line of output will uniquely identify the rule of the automaton.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A127834 extends FiniteSequence {

  /** Construct the sequence. */
  public A127834() {
    super(1, FINITE, new Z[0]);
    for (int n = 0; n < 256; ++n) {
      final int bits = n | n << 8;
      int seen = 0;
      for (int k = 0; k < 8; ++k) {
        seen |= 1 << ((bits >>> k) & 7);
      }
      if (seen == 255) {
        add(Z.valueOf(n));
      }
    }
  }
}
