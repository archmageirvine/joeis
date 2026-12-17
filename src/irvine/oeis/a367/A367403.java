package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367403 Number of integer partitions of n whose semi-sums do not cover an interval of positive integers.
 * @author Gregory Morse
 */
public class A367403 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367403() {
    super(false, false, p -> !interval(p));
  }
}
