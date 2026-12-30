package irvine.oeis.a307;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A307726 Number of partitions of n into 2 prime powers (not including 1).
 * @author Gregory Morse
 */
public class A307726 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A307726() {
    super(0, 2, 2, k -> k > 1 && Predicates.PRIME_POWER.is(k), false);
  }
}
