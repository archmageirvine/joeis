package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382340 Triangle read by rows: T(n,k) is the number of partitions of a 3-colored set of n objects into exactly k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A382340 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382340() {
    super(i -> (i + 1L) * (i + 2L) / 2);
  }
}
