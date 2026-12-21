package irvine.oeis.a332;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332276 Heinz numbers of widely totally normal integer partitions.
 * @author Gregory Morse
 */
public class A332276 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A332276() {
    super(true, PartitionRuns.NORMAL);
  }
}
