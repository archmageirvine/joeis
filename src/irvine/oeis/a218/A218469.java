package irvine.oeis.a218;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A218469 Number of partitions of n into at most three distinct primes (including 1).
 * @author Gregory Morse
 */
public class A218469 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A218469() {
    super(1, 1, 3, k -> k == 1 || Predicates.PRIME.is(k), true);
  }
}
