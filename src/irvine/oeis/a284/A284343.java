package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A284343 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers and y &lt;= z such that 2*x + y - z is either zero or a power of 8 (including 8^0 = 1).
 * @author Gregory Morse
 */
public class A284343 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A284343() {
    super(0, 0, (x, y, z, w) -> y <= z
      && (2 * x + y == z || Predicates.BASE_POWER.is(8, 2 * x + y - z)));
  }
}
