package irvine.oeis.a182;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A182730 Even-indexed rows of triangle A141285.
 * @author Gregory Morse
 */
public class A182730 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A182730() {
    super(1, 0, 2, true, Statistic.MAXIMUM);
  }
}
