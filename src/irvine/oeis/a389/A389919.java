package irvine.oeis.a389;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A389919 Number of integer partitions of n whose first differences are not all distinct.
 * @author Gregory Morse
 */
public class A389919 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A389919() {
    super(0, false, A389919::repeated);
  }
}
