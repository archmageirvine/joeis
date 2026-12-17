package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367398 Number of integer partitions of n whose length is not a semi-sum of the parts.
 * @author Gregory Morse
 */
public class A367398 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367398() {
    super(false, true, p -> !pair(p, p.length));
  }
}
