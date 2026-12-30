package irvine.oeis.a223;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A223893 Number of partitions of n into at most three distinct primes.
 * @author Gregory Morse
 */
public class A223893 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A223893() {
    super(1, 1, 3, Predicates.PRIME::is, true);
  }
}
