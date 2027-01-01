package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A283273 Number of ways to write n as x^2 + y^2 + z^2 with x,y integers and z a nonnegative integer such that x + 2*y + 3*z is a square or twice a square.
 * @author Gregory Morse
 */
public class A283273 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A283273() {
    super(0, SIGNED_X | SIGNED_Y, (x, y, z, w) -> {
      final long s = x + 2 * y + 3 * z;
      return w == 0 && s >= 0 && (Predicates.SQUARE.is(s) || Predicates.SQUARE.is(2 * s));
    });
  }
}
