package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272888 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w*(x^2 + 8*y^2 - z^2) a square, where w,x,y are nonnegative integers and z is a positive integer.
 * @author Gregory Morse
 */
public class A272888 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272888() {
    super(1, 0, (x, y, z, w) -> z > 0
      && Predicates.SQUARE.is(w * (x * x + 8 * y * y - z * z)));
  }
}
