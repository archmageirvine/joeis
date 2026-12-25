package irvine.oeis.a323;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A323432 Number of semistandard rectangular plane partitions of n.
 * @author Gregory Morse
 */
public class A323432 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A323432() {
    super(Mode.SEMISTANDARD, 0);
  }
}
