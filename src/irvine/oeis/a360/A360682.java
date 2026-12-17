package irvine.oeis.a360;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A360682 Number of integer partitions of n of length &gt; 2 whose second differences have median 0.
 * @author Gregory Morse
 */
public class A360682 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A360682() {
    super(0, false, A360682::zeroMedian);
  }
}
