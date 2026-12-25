package irvine.oeis.a245;

import irvine.oeis.triangle.PartitionParityTriangle;

/**
 * A245843 Triangle T read by rows: T(n,k) = Total number of even parts in all partitions of n with at most k parts, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A245843 extends PartitionParityTriangle {

  /** Construct the sequence. */
  public A245843() {
    super(true, true);
  }
}
