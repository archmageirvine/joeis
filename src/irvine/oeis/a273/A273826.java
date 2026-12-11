package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273826 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x*y + y*z + z*w a fourth power, where x is a positive integer, y is a nonnegative integer, and z and w are integers.
 * @author Gregory Morse
 */
public class A273826 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273826() {
    super(1, SIGNED_Z | SIGNED_W, (x, y, z, w) -> x > 0
      && x * y + y * z + z * w >= 0
      && Predicates.BIQUADRATE.is(x * y + y * z + z * w));
  }
}
