package irvine.oeis.a327;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A327641 Number of partitions of n into divisors d of n such that n/d is squarefree.
 * @author Gregory Morse
 */
public class A327641 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A327641() {
    super(0, (n, d) -> Predicates.SQUARE_FREE.is(n / d), Multiplicity.UNRESTRICTED);
  }
}
