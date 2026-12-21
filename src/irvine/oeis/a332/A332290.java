package irvine.oeis.a332;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332290 Heinz numbers of widely alternately co-strongly normal integer partitions.
 * @author Gregory Morse
 */
public class A332290 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A332290() {
    super(true, PartitionRuns.NORMAL_CO_ALTERNATE);
  }
}
