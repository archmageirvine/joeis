package irvine.oeis.a355;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A355195 Number of partitions of n that do not contain odd primes as parts.
 * @author Gregory Morse
 */
public class A355195 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A355195() {
    super(0, false, k -> k == 2 || !Predicates.PRIME.is(k));
  }
}
