package irvine.oeis.a196;

import irvine.oeis.triangle.ColexPartitionStatistic;

/**
 * A196931 Triangle read by rows in which row n lists in nondecreasing order the smallest part of every partition of n.
 * @author Gregory Morse
 */
public class A196931 extends ColexPartitionStatistic {

  /** Construct the sequence. */
  public A196931() {
    super(0, 0, 1, false, Statistic.MINIMUM);
  }
}
