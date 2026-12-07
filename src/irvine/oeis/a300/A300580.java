package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;

/**
 * A300580 Number of partitions of n into prime power parts (not including 1) that do not divide n.
 * @author Gregory Morse
 */
public class A300580 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A300580() {
    super(d -> Predicates.PRIME_POWER.is(d), false);
  }
}
