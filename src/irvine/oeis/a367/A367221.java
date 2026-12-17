package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367221 Number of strict integer partitions of n whose length (number of parts) cannot be written as a nonnegative linear combination of the parts.
 * @author Gregory Morse
 */
public class A367221 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367221() {
    super(true, false, p -> !lengthSum(p, true));
  }
}
