package irvine.oeis.a225;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A225245 Number of partitions of n into distinct squarefree divisors of n.
 * @author Gregory Morse
 */
public class A225245 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A225245() {
    super(0, (n, d) -> Predicates.SQUARE_FREE.is(d), Multiplicity.DISTINCT);
  }
}
