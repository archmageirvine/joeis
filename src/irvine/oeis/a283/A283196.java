package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A283196 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with 2*x + y and 2*x + z both squares, where x,y,z are integers with |y| &lt;= |z|, and w is a positive integer.
 * @author Gregory Morse
 */
public class A283196 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A283196() {
    super(1, SIGNED_X | SIGNED_Y | SIGNED_Z, (x, y, z, w) -> w > 0
      && Math.abs(y) <= Math.abs(z)
      && Predicates.SQUARE.is(2 * x + y)
      && Predicates.SQUARE.is(2 * x + z));
  }
}
