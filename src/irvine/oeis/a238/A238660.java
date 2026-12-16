package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238660 Number of partitions of n having population standard deviation = 2.
 * @author Gregory Morse
 */
public class A238660 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238660() {
    super(1, false, p -> deviation(p, 2) == 0);
  }
}
