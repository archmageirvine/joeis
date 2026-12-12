package irvine.oeis.a325;

import irvine.oeis.PartitionGapSequence;

/**
 * A325350 Number of integer partitions of n whose augmented differences are weakly decreasing.
 * @author Gregory Morse
 */
public class A325350 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A325350() {
    super(Order.NONINCREASING, true);
  }
}
