package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367411 Number of strict integer partitions of n whose semi-sums do not cover an interval of positive integers.
 * @author Gregory Morse
 */
public class A367411 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367411() {
    super(true, false, p -> !interval(p));
  }
}
