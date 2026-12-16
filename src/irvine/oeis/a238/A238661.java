package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238661 Number of partitions of n having standard deviation \u03c3 &gt; 2.
 * @author Gregory Morse
 */
public class A238661 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238661() {
    super(1, false, p -> deviation(p, 2) > 0);
  }
}
