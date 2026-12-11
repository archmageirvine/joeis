package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282013 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both x and 49*x + 48*(y-z) are squares.
 * @author Gregory Morse
 */
public class A282013 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282013() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(49 * x + 48 * (y - z)));
  }
}
