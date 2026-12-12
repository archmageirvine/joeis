package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320509 Number of partitions of n such that the successive differences of consecutive parts are nonincreasing, and first difference &lt;= first part.
 * @author Gregory Morse
 */
public class A320509 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320509() {
    super(Order.NONDECREASING, true);
  }
}
