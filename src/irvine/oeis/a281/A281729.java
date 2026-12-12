package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281729 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,z positive integers and y,w nonnegative integers such that both 9*x^2 + 246*x*y + y^2 and 9*z^2 + 666*z*w + w^2 are squares.
 * @author Gregory Morse
 */
public class A281729 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281729() {
    super(1, 0, (x, y, z, w) -> x > 0
      && z > 0
      && Predicates.SQUARE.is(9 * x * x + 246 * x * y + y * y)
      && Predicates.SQUARE.is(9 * z * z + 666 * z * w + w * w));
  }
}
