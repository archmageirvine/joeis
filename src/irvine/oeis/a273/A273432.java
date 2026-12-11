package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273432 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with 2*x + y - z a nonnegative cube, where x,y,z,w are nonnegative integers with y &lt;= z.
 * @author Gregory Morse
 */
public class A273432 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273432() {
    super(0, 0, (x, y, z, w) -> y <= z
      && 2 * x + y >= z
      && Predicates.CUBE.is(2 * x + y - z));
  }
}
