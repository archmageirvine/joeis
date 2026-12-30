package irvine.oeis.a183;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A183103 a(n) = product of non-powerful divisors d of n.
 * @author Gregory Morse
 */
public class A183103 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A183103() {
    super(1, Z.ONE, Z::multiply, (n, d) -> !Predicates.SQUAREFUL.is(d) ? d : Z.ONE);
  }
}
