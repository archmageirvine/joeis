package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367219 Number of integer partitions of n whose length cannot be written as a nonnegative linear combination of the distinct parts.
 * @author Gregory Morse
 */
public class A367219 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367219() {
    super(false, false, p -> !lengthSum(p, true));
  }
}
