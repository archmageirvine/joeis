package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A284289 Number of partitions of n into prime power divisors of n (not including 1).
 * @author Gregory Morse
 */
public class A284289 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A284289() {
    super(0, (n, d) -> Predicates.PRIME_POWER.is(d), Multiplicity.UNRESTRICTED);
  }
}
