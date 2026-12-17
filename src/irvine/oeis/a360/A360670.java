package irvine.oeis.a360;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A360670 Number of integer partitions of n whose parts have the same mean as their negated first differences.
 * @author Gregory Morse
 */
public class A360670 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A360670() {
    super(0, true, A360670::equalMeans);
  }
}
