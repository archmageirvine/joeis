package irvine.oeis.a364;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A364675 Number of integer partitions of n whose nonzero first differences are a submultiset of the parts.
 * @author Gregory Morse
 */
public class A364675 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A364675() {
    super(0, true, p -> containsGaps(p, true));
  }
}
