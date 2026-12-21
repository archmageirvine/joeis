package irvine.oeis.a332;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332291 Heinz numbers of widely totally strongly normal integer partitions.
 * @author Gregory Morse
 */
public class A332291 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A332291() {
    super(true, PartitionRuns.NORMAL_STRONG);
  }
}
