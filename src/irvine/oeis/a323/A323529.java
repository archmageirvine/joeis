package irvine.oeis.a323;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A323529 Number of strict square plane partitions of n.
 * @author Gregory Morse
 */
public class A323529 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A323529() {
    super(Mode.SQUARE_DISTINCT, 0);
  }
}
