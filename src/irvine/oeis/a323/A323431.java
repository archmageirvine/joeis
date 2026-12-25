package irvine.oeis.a323;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A323431 Number of strict rectangular plane partitions of n.
 * @author Gregory Morse
 */
public class A323431 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A323431() {
    super(Mode.DISTINCT, 0);
  }
}
