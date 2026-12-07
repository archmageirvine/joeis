package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339241 Number of partitions of n into prime power parts (including 1) where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339241 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339241() {
    super(n -> n == 1 || Predicates.PRIME_POWER.is(n));
  }
}
