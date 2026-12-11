package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281941 Number of ways to write n as w^2 + x^2 + y^2 + z^2 with w and w + x + y + z both squares, where w,x,y,z are integers with |x| &lt;= |y| &lt;= |z|.
 * @author Gregory Morse
 */
public class A281941 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281941() {
    super(0, SIGNED_X | SIGNED_Y | SIGNED_Z, (x, y, z, w) -> Math.abs(x) <= Math.abs(y)
      && Math.abs(y) <= Math.abs(z)
      && Predicates.SQUARE.is(w)
      && Predicates.SQUARE.is(w + x + y + z));
  }
}
