package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273875 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with x*y + 2*y*z + 4*z*x a nonnegative cube, where w,x,y,z are integers with w &gt;= 0 and x &gt; 0.
 * @author Gregory Morse
 */
public class A273875 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273875() {
    super(1, SIGNED_Y | SIGNED_Z, (x, y, z, w) -> x > 0
      && x * y + 2 * y * z + 4 * z * x >= 0
      && Predicates.CUBE.is(x * y + 2 * y * z + 4 * z * x));
  }
}
