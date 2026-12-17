package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367402 Number of integer partitions of n whose semi-sums cover an interval of positive integers.
 * @author Gregory Morse
 */
public class A367402 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367402() {
    super(false, true, p -> interval(p));
  }
}
