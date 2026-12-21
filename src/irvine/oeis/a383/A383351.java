package irvine.oeis.a383;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A383351 Triangle read by rows: T(n, k) is the number of partitions of a 2-colored set of n objects into k parts where 0 &lt;= k &lt;= n, and each part is one of 2 kinds.
 * @author Gregory Morse
 */
public class A383351 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A383351() {
    super(i -> 2L * (i + 1));
  }
}
