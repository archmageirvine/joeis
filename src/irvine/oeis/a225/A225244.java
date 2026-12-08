package irvine.oeis.a225;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A225244 Number of partitions of n into squarefree divisors of n.
 * @author Gregory Morse
 */
public class A225244 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A225244() {
    super(0, (n, d) -> Predicates.SQUARE_FREE.is(d), Multiplicity.UNRESTRICTED);
  }
}
