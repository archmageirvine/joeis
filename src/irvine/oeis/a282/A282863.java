package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282863 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that 72*x^3 + (y-z)^3 is an even square.
 * @author Gregory Morse
 */
public class A282863 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282863() {
    super(0, 0, (x, y, z, w) -> (72 * x * x * x + (y - z) * (y - z) * (y - z)) % 4 == 0
      && Predicates.SQUARE.is(72 * x * x * x + (y - z) * (y - z) * (y - z)));
  }
}
