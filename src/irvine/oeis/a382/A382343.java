package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382343 Triangle read by rows: T(n, k) is the number of partitions of n into k parts where 0 &lt;= k &lt;= n, and each part is one of 3 kinds.
 * @author Gregory Morse
 */
public class A382343 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382343() {
    super(i -> 3);
  }
}
