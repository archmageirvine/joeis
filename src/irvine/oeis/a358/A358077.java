package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A358077 Sum of the nonprime divisors of n whose divisor complement is squarefree.
 * @author Gregory Morse
 */
public class A358077 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A358077() {
    super(1, Z.ZERO, Z::add, (n, d) -> !d.isProbablePrime() && Predicates.SQUARE_FREE.is(n.divide(d)) ? d : Z.ZERO);
  }
}
