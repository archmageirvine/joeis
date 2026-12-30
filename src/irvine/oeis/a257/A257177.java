package irvine.oeis.a257;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A257177 Number of partitions of n into 2 or 3 primes.
 * @author Gregory Morse
 */
public class A257177 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A257177() {
    super(1, 2, 3, Predicates.PRIME::is, false);
  }
}
