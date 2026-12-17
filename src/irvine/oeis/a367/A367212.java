package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367212 Number of integer partitions of n whose length (number of parts) is equal to the sum of some submultiset.
 * @author Gregory Morse
 */
public class A367212 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367212() {
    super(false, true, p -> lengthSum(p, false));
  }
}
