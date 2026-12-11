package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281945 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both x and x + y - z are powers of two (including 2^0 = 1).
 * @author Gregory Morse
 */
public class A281945 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281945() {
    super(1, 0, (x, y, z, w) -> Predicates.POWER_OF_TWO.is(x)
      && Predicates.POWER_OF_TWO.is(x + y - z));
  }
}
