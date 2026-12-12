package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A283617 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w integers and 0 &lt;= z &lt;= w such that x^3 + 2*y^3 is a square.
 * @author Gregory Morse
 */
public class A283617 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A283617() {
    super(0, SIGNED_X | SIGNED_Y, (x, y, z, w) -> 0 <= z
      && z <= w
      && Predicates.SQUARE.is(x * x * x + 2 * y * y * y));
  }
}
