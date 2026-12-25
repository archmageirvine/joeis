package irvine.oeis.a394;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A394283 Number of rectangular plane partitions of n with exactly 2 rows and with rows and columns strictly decreasing.
 * @author Gregory Morse
 */
public class A394283 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A394283() {
    super(Mode.STRICT, 2);
  }
}
