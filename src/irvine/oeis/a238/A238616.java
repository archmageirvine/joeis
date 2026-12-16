package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238616 Number of partitions of n having standard deviation \u03c3 &lt; 1.
 * @author Gregory Morse
 */
public class A238616 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238616() {
    super(1, false, p -> deviation(p, 1) < 0);
  }
}
