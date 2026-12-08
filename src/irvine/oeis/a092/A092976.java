package irvine.oeis.a092;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartDivisorPartitions;

/**
 * A092976 Consider all partitions of n into parts all of which are divisors of n; a(n) = number of distinct values taken by the product of the parts.
 * taken by the product of the parts.
 * @author Gregory Morse
 */
public class A092976 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A092976() {
    // Splitting composite parts into prime factors preserves the product
    // and does not increase the sum. Fill with ones.
    super(0, (n, d) -> d == 1 || Predicates.PRIME.is(d), Multiplicity.UNRESTRICTED);
  }
}
