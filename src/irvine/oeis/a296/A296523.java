package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A296523 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x &gt; 0, y &gt;= 0 and 0 &lt;= z &lt;= w such that 64*x^2 + 65*y^2 = q^2 for some practical number q.
 * @author Gregory Morse
 */
public class A296523 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A296523() {
    super(1, 0, (x, y, z, w) -> {
      if (x == 0 || z > w) {
        return false;
      }
      final long s = 64 * x * x + 65 * y * y;
      final long q = Functions.SQRT.l(s);
      return q * q == s && Predicates.PRACTICAL.is(q);
    });
  }
}
