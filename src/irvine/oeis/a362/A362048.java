package irvine.oeis.a362;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A362048
 * @author Gregory Morse
 */
public class A362048 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A362048() {
    super(1, false, p -> p.length <= median2(p));
  }
}
