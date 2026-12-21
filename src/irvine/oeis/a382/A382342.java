package irvine.oeis.a382;

import irvine.oeis.triangle.ColoredPartitionTriangle;

/**
 * A382342 Triangle read by rows: T(n, k) is the number of partitions of n into k parts where 0 &lt;= k &lt;= n, and each part is one of two kinds.
 * @author Gregory Morse
 */
public class A382342 extends ColoredPartitionTriangle {

  /** Construct the sequence. */
  public A382342() {
    super(i -> 2);
  }
}
