package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238659 Number of partitions of n having standard deviation \u03c3 &lt;= 2.
 * @author Gregory Morse
 */
public class A238659 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238659() {
    super(1, false, p -> deviation(p, 2) <= 0);
  }
}
