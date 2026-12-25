package irvine.oeis.a399;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A399486 Number of strict triangular plane partitions of n.
 * @author Gregory Morse
 */
public class A399486 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A399486() {
    super(Mode.STAIRCASE_DISTINCT, 0);
  }
}
