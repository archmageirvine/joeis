package irvine.oeis.a124;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A124943 Table read by rows: number of partitions of n with k as low median.
 * @author Gregory Morse
 */
public class A124943 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A124943() {
    super(1, false, (n, p) -> p[p.length / 2]);
  }
}
