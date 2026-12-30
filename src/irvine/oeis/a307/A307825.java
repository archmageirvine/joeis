package irvine.oeis.a307;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A307825 Number of partitions of n into 3 distinct prime powers (not including 1).
 * @author Gregory Morse
 */
public class A307825 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A307825() {
    super(0, 3, 3, k -> k > 1 && Predicates.PRIME_POWER.is(k), true);
  }
}
