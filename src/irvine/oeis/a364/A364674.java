package irvine.oeis.a364;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A364674 Number of integer partitions of n containing all of their own nonzero first differences.
 * @author Gregory Morse
 */
public class A364674 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A364674() {
    super(0, true, p -> containsGaps(p, false));
  }
}
