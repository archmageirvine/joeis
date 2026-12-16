package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238618 Number of partitions of n having standard deviation \u03c3 = 1.
 * @author Gregory Morse
 */
public class A238618 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238618() {
    super(1, false, p -> deviation(p, 1) == 0);
  }
}
