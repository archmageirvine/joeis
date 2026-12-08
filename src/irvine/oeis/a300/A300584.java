package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;

/**
 * A300584 Number of partitions of n into distinct prime power parts (not including 1) that do not divide n.
 * @author Gregory Morse
 */
public class A300584 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A300584() {
    super(d -> Predicates.PRIME_POWER.is(d), true);
  }
}
