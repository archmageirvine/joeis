package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317258 Heinz numbers of integer partitions that are not totally nonincreasing.
 * @author Gregory Morse
 */
public class A317258 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317258() {
    super(false, PartitionRuns.CO_ALTERNATE.negate());
  }
}
