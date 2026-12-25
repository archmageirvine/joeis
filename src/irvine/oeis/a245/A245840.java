package irvine.oeis.a245;

import irvine.oeis.triangle.PartitionParityTriangle;

/**
 * A245840 Triangle T read by rows: T(n,k) = Total number of odd parts in all partitions of n with exactly k parts, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A245840 extends PartitionParityTriangle {

  /** Construct the sequence. */
  public A245840() {
    super(false, false);
  }
}
