package irvine.oeis.a332;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332293 Heinz numbers of widely totally co-strongly normal integer partitions.
 * @author Gregory Morse
 */
public class A332293 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A332293() {
    super(true, PartitionRuns.NORMAL_CO_STRONG);
  }
}
