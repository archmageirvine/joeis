package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367213 Number of integer partitions of n whose length (number of parts) is not equal to the sum of any submultiset.
 * @author Gregory Morse
 */
public class A367213 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367213() {
    super(false, false, p -> !lengthSum(p, false));
  }
}
