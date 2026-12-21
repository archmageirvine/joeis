package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A316529 Heinz numbers of totally strong integer partitions.
 * @author Gregory Morse
 */
public class A316529 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316529() {
    super(true, PartitionRuns.STRONG);
  }
}
