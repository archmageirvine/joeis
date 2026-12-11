package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281977 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both x and -7*x - 8*y + 8*z + 16*w are squares.
 * @author Gregory Morse
 */
public class A281977 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281977() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(-7 * x - 8 * y + 8 * z + 16 * w));
  }
}
