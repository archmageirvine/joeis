package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367214 Number of strict integer partitions of n whose length (number of parts) is equal to the sum of some submultiset.
 * @author Gregory Morse
 */
public class A367214 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367214() {
    super(true, true, p -> lengthSum(p, false));
  }
}
