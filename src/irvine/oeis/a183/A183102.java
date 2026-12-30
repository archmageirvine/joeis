package irvine.oeis.a183;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A183102 a(n) = product of powerful divisors d of n.
 * @author Gregory Morse
 */
public class A183102 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A183102() {
    super(1, Z.ONE, Z::multiply, (n, d) -> Predicates.SQUAREFUL.is(d) ? d : Z.ONE);
  }
}
