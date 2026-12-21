package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382339 Triangle read by rows: T(n,k) is the number of partitions of a 2-colored set of n objects into exactly k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A382339 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382339() {
    super(i -> i + 1L);
  }
}
