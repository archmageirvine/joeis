package irvine.oeis.a323;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A323088 Number of strict integer partitions of n using numbers that are not perfect powers.
 * @author Gregory Morse
 */
public class A323088 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A323088() {
    super(0, true, k -> k > 1 && !Predicates.POWER.is(k));
  }
}
