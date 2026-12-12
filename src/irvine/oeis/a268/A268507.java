package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A268507 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w &gt; 0, w &gt;= x &lt;= y &lt;= z such that x^2*y^2 + y^2*z^2 + z^2*x^2 is a square, where w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A268507 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A268507() {
    super(1, 0, (x, y, z, w) -> w > 0
      && w >= x
      && x <= y
      && y <= z
      && Predicates.SQUARE.is(x * x * y * y + y * y * z * z + z * z * x * x));
  }
}
