package irvine.oeis.a395;

import irvine.oeis.partition.RectangularPlanePartitionSeries;

/**
 * A395925 Number of rectangular plane partitions of n with exactly 3 rows.
 * @author Gregory Morse
 */
public class A395925 extends RectangularPlanePartitionSeries {
  /** Construct the sequence. */
  public A395925() {
    super(Mode.WEAK, 3);
  }
}
