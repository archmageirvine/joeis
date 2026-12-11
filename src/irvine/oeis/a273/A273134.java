package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273134 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (x+8*y+8*z+15*w)^2+(6*(x+y+z+w))^2 a square, where x,y,z,w are nonnegative integers with y &lt; z.
 * @author Gregory Morse
 */
public class A273134 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273134() {
    super(1, 0, (x, y, z, w) -> y < z
      && Predicates.SQUARE.is((x + 8 * y + 8 * z + 15 * w) * (x + 8 * y + 8 * z + 15 * w) + 36 * (x + y + z + w) * (x + y + z + w)));
  }
}
