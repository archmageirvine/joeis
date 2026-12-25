package irvine.oeis.a245;

import irvine.oeis.triangle.PartitionParityTriangle;

/**
 * A245842 Triangle T read by rows: T(n,k) = Total number of even parts in all partitions of n with exactly k parts, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A245842 extends PartitionParityTriangle {

  /** Construct the sequence. */
  public A245842() {
    super(true, false);
  }
}
