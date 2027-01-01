package irvine.oeis.a321;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A321346 Number of integer partitions of n containing no prime powers &gt; 1.
 * @author Gregory Morse
 */
public class A321346 extends PartSizePartitions {

  /** Construct the sequence. */
  public A321346() {
    super(0, new FilterNumberSequence(1, 1, n -> n == 1 || !Predicates.PRIME_POWER.is(n)));
  }
}
