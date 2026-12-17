package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367218 Number of integer partitions of n whose length can be written as a nonnegative linear combination of the distinct parts.
 * @author Gregory Morse
 */
public class A367218 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367218() {
    super(false, true, p -> lengthSum(p, true));
  }
}
