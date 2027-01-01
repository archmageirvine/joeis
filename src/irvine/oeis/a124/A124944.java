package irvine.oeis.a124;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A124944 Table, number of partitions of n with k as high median.
 * @author Gregory Morse
 */
public class A124944 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A124944() {
    super(1, false, (n, p) -> p[(p.length - 1) / 2]);
  }
}
