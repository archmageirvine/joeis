package irvine.oeis.a332;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332297 Number of narrowly totally strongly normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332297 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A332297() {
    super(PartitionRuns.NARROW_STRONG);
  }
}
