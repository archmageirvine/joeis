package irvine.oeis.a323;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.RectangularArray;

/**
 * A323718 Array read by antidiagonals upwards where A(n,k) is the number of k-times partitions of n.
 * @author Gregory Morse
 */
public class A323718 extends RectangularArray {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(false, NestedPartitions.Statistic.COUNT);

  /** Construct the sequence. */
  public A323718() {
    super(PARTITIONS::at);
  }
}
