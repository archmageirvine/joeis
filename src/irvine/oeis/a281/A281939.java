package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281939 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x - y and 3*z + w both squares, where x,y,z are nonnegative integers and w is an integer.
 * @author Gregory Morse
 */
public class A281939 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281939() {
    super(0, SIGNED_W, (x, y, z, w) -> Predicates.SQUARE.is(x - y)
      && Predicates.SQUARE.is(3 * z + w));
  }
}
