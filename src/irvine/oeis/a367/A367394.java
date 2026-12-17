package irvine.oeis.a367;

import irvine.oeis.PartitionSumConditions;

/**
 * A367394 Number of integer partitions of n whose length is a semi-sum of the parts.
 * @author Gregory Morse
 */
public class A367394 extends PartitionSumConditions {

  /** Construct the sequence. */
  public A367394() {
    super(false, false, p -> pair(p, p.length));
  }
}
