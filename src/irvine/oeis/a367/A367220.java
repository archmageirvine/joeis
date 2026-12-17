package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367220 Number of strict integer partitions of n whose length (number of parts) can be written as a nonnegative linear combination of the parts.
 * @author Gregory Morse
 */
public class A367220 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367220() {
    super(true, true, p -> lengthSum(p, true));
  }
}
