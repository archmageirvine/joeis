package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238662 Number of partitions of n having population standard deviation &gt;= 2.
 * @author Gregory Morse
 */
public class A238662 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238662() {
    super(1, false, p -> deviation(p, 2) >= 0);
  }
}
