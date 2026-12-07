package irvine.oeis.a286;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A286852 Number of partitions of n into unitary prime divisors of n.
 * @author Gregory Morse
 */
public class A286852 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A286852() {
    super(0, (n, d) -> Predicates.PRIME.is(d) && n / d % d != 0, Multiplicity.UNRESTRICTED);
  }
}
