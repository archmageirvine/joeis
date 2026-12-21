package irvine.oeis.a332;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332292 Number of widely alternately strongly normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332292 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A332292() {
    super(PartitionRuns.NORMAL_ALTERNATE);
  }
}
