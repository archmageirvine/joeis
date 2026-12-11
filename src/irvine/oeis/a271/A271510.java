package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271510 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x &gt;= y &gt;= 0, z &gt;= 0 and w &gt;= 0 such that x^2 + 8*y^2 + 16*z^2 is a square.
 * @author Gregory Morse
 */
public class A271510 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271510() {
    super(0, 0, (x, y, z, w) -> x >= y
      && Predicates.SQUARE.is(x * x + 8 * y * y + 16 * z * z));
  }
}
