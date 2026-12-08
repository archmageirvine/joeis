package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339218 Number of partitions of n into prime parts where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339218 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339218() {
    super(n -> Predicates.PRIME.is(n));
  }
}
