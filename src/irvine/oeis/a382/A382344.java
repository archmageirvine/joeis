package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382344 Triangle read by rows: T(n, k) is the number of partitions of n into k parts where 0 &lt;= k &lt;= n, and each part is one of 4 kinds.
 * @author Gregory Morse
 */
public class A382344 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382344() {
    super(i -> 4);
  }
}
