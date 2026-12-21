package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382341 Triangle read by rows: T(n,k) is the number of partitions of a 4-colored set of n objects into exactly k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A382341 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382341() {
    super(i -> (i + 1L) * (i + 2L) * (i + 3L) / 6);
  }
}
