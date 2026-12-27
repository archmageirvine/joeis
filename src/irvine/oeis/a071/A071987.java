package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A071987 225 written in base 15-n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A071987 extends FiniteSequence {

  /** Construct the sequence. */
  public A071987() {
    super(0, FINITE, new Z[0]);
    for (int base = 15; base > 1; --base) {
      add(new Z(Integer.toString(225, base)));
    }
  }
}
