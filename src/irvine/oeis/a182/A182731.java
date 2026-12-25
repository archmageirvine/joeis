package irvine.oeis.a182;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A182731 Odd-indexed rows of triangle A141285.
 * @author Gregory Morse
 */
public class A182731 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A182731() {
    super(1, 1, 2, true, Statistic.MAXIMUM);
  }
}
