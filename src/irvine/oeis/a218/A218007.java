package irvine.oeis.a218;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A218007 Number of partitions of n into at most three primes (including 1).
 * @author Gregory Morse
 */
public class A218007 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A218007() {
    super(1, 1, 3, k -> k == 1 || Predicates.PRIME.is(k), false);
  }
}
