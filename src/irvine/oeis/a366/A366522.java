package irvine.oeis.a366;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366522 Largest squarefree divisor of n which is &lt; sqrt(n), for n &gt;= 2; a(1) = 1.
 * @author Gregory Morse
 */
public class A366522 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366522() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) < 0 && Predicates.SQUARE_FREE.is(d) ? d : Z.ONE);
  }
}
