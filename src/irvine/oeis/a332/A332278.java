package irvine.oeis.a332;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332278 Number of widely totally co-strongly normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332278 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A332278() {
    super(PartitionRuns.NORMAL_CO_STRONG);
  }
}
