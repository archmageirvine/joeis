package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271721 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x &gt;= y &gt;= z &gt;= 0, x &gt; 0 and w &gt;= z such that (x-y)*(w-z) is a square.
 * @author Gregory Morse
 */
public class A271721 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271721() {
    super(1, 0, (x, y, z, w) -> x > 0
      && x >= y
      && y >= z
      && w >= z
      && Predicates.SQUARE.is((x - y) * (w - z)));
  }
}
