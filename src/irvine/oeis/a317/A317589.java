package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317589 Heinz numbers of uniformly normal integer partitions.
 * @author Gregory Morse
 */
public class A317589 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317589() {
    super(true, PartitionRuns.UNIFORM);
  }
}
