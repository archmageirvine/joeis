package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367215 Number of strict integer partitions of n whose length (number of parts) is not equal to the sum of any subset.
 * @author Gregory Morse
 */
public class A367215 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367215() {
    super(true, false, p -> !lengthSum(p, false));
  }
}
