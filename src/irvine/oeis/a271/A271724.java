package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271724 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w*(x+2*y+3*z) a square, where w,x,y,z are nonnegative integers with x &gt; 0.
 * @author Gregory Morse
 */
public class A271724 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271724() {
    super(1, 0, (x, y, z, w) -> x > 0
      && Predicates.SQUARE.is(w * (x + 2 * y + 3 * z)));
  }
}
