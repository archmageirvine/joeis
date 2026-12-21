package irvine.oeis.a332;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332289 Number of widely alternately co-strongly normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332289 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A332289() {
    super(PartitionRuns.NORMAL_CO_ALTERNATE);
  }
}
