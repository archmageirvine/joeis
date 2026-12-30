package irvine.oeis.a341;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A341945 Number of partitions of n into 2 primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341945 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A341945() {
    super(2, 2, 2, k -> k == 1 || Predicates.PRIME.is(k), false);
  }
}
