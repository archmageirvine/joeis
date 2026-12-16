package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238619 Number of partitions of n having population standard deviation &gt; 1.
 * @author Gregory Morse
 */
public class A238619 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238619() {
    super(1, false, p -> deviation(p, 1) > 0);
  }
}
