package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238656 Number of partitions of n having standard deviation \u03c3 &gt; 4.
 * @author Gregory Morse
 */
public class A238656 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238656() {
    super(1, false, p -> deviation(p, 4) > 0);
  }
}
