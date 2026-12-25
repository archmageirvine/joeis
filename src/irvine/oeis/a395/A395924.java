package irvine.oeis.a395;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A395924 Number of rectangular plane partitions of n with exactly 2 rows.
 * @author Gregory Morse
 */
public class A395924 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A395924() {
    super(Mode.WEAK, 2);
  }
}
