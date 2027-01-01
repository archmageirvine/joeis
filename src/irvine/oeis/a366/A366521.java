package irvine.oeis.a366;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366521 Largest squarefree divisor of n which is &lt;= sqrt(n).
 * @author Gregory Morse
 */
public class A366521 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366521() {
    super(1, Z.ONE, Z::max, (n, d) -> d.square().compareTo(n) <= 0 && Predicates.SQUARE_FREE.is(d) ? d : Z.ONE);
  }
}
