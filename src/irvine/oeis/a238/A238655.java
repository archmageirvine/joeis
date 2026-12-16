package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238655 Number of partitions of n having standard deviation \u03c3 &gt; 3.
 * @author Gregory Morse
 */
public class A238655 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238655() {
    super(1, false, p -> deviation(p, 3) > 0);
  }
}
