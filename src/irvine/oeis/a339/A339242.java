package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339242 Number of partitions of n into prime power parts (1 excluded) where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339242 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339242() {
    super(n -> Predicates.PRIME_POWER.is(n));
  }
}
