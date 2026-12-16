package irvine.oeis.a239;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239143 Number of strict partitions of n having standard deviation \u03c3 &gt;= 1.
 * @author Gregory Morse
 */
public class A239143 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239143() {
    super(1, false, p -> strict(p) && deviation(p, 1) >= 0);
  }
}
