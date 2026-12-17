package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367410 Number of strict integer partitions of n whose semi-sums cover an interval of positive integers.
 * @author Gregory Morse
 */
public class A367410 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367410() {
    super(true, true, p -> interval(p));
  }
}
