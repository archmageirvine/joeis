package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273458 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x-y+z+w a nonnegative cube, where x,y,z,w are integers with x &gt;= y &gt;= 0 and x &gt;= |z| &lt;= |w|.
 * @author Gregory Morse
 */
public class A273458 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273458() {
    super(0, SIGNED_Z | SIGNED_W, (x, y, z, w) -> x >= y
      && y >= 0
      && x >= Math.abs(z)
      && Math.abs(z) <= Math.abs(w)
      && x - y + z + w >= 0
      && Predicates.CUBE.is(x - y + z + w));
  }
}
