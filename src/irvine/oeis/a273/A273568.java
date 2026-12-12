package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273568 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w + x + 2*y - 4*z twice a nonnegative cube, where w is an integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A273568 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273568() {
    super(0, SIGNED_W, (x, y, z, w) -> w + x + 2 * y >= 4 * z
      && (w + x) % 2 == 0
      && Predicates.CUBE.is((w + x + 2 * y - 4 * z) / 2));
  }
}
