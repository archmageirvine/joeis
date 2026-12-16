package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363740 Number of integer partitions of n whose median appears more times than any other part, i.e., partitions containing a unique mode equal to the median.
 * @author Gregory Morse
 */
public class A363740 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363740() {
    super(1, false, p -> median2(p) == 2L * mode(p));
  }
}
