package irvine.oeis.a394;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A394348 Number of rectangular plane partitions of n with exactly 3 rows and with rows and columns strictly decreasing.
 * @author Gregory Morse
 */
public class A394348 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A394348() {
    super(Mode.STRICT, 3);
  }
}
