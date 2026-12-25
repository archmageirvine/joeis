package irvine.oeis.a323;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A323430 Number of rectangular plane partitions of n with strictly decreasing rows and columns.
 * @author Gregory Morse
 */
public class A323430 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A323430() {
    super(Mode.STRICT, 0);
  }
}
