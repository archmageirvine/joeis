package irvine.oeis.a335;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A335376 Heinz numbers of totally co-strong integer partitions.
 * @author Gregory Morse
 */
public class A335376 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A335376() {
    super(true, PartitionRuns.CO_STRONG);
  }
}
