package irvine.oeis.a366;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A366649 Largest prime power (including 1) proper divisor of n, for n &gt;= 2; a(1) = 1.
 * @author Gregory Morse
 */
public class A366649 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A366649() {
    super(1, Z.ONE, Z::max, (n, d) -> !d.equals(n) && Predicates.PRIME_POWER.is(d) ? d : Z.ONE);
  }
}
