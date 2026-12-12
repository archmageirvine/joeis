package irvine.oeis.a381;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A381874 Numbers whose set of divisors can be partitioned: a) into two disjoint subsets with equal sums and cardinalities, and b) into two disjoint subsets with equal products and cardinalities.
 * @author Gregory Morse
 */
public class A381874 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A381874() {
    super(1, n -> DivisorBisection.exists(n, Kind.ORDINARY, true) && DivisorSetPartitions.equalProducts(n, true));
  }
}
