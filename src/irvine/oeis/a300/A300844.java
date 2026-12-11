package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300844 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that x or 2*y or z is a square and (12*x)^2 + (21*y)^2 + (28*z)^2 is also a square.
 * @author Gregory Morse
 */
public class A300844 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300844() {
    super(0, 0, (x, y, z, w) -> (Predicates.SQUARE.is(x) || Predicates.SQUARE.is(2 * y) || Predicates.SQUARE.is(z))
      && Predicates.SQUARE.is(144 * x * x + 441 * y * y + 784 * z * z));
  }
}
