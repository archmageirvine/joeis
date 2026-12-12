package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282014 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both x and 121*x + 48*(y-z) are squares.
 * @author Gregory Morse
 */
public class A282014 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282014() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(121 * x + 48 * (y - z)));
  }
}
