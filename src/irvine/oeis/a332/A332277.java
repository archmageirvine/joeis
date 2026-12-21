package irvine.oeis.a332;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332277 Number of widely totally normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332277 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A332277() {
    super(PartitionRuns.NORMAL);
  }
}
