package irvine.oeis.a323;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A323530 Number of square plane partitions of n with strictly decreasing rows and columns.
 * @author Gregory Morse
 */
public class A323530 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A323530() {
    super(Mode.SQUARE_STRICT, 0);
  }
}
