package irvine.oeis.a306;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A306433 Number of partitions of n into 2 distinct prime powers (not including 1).
 * @author Gregory Morse
 */
public class A306433 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A306433() {
    super(0, 2, 2, k -> k > 1 && Predicates.PRIME_POWER.is(k), true);
  }
}
