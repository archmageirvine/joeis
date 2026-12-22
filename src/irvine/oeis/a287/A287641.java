package irvine.oeis.a287;

import irvine.oeis.RecentBlockPartitions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A287641 Number A(n,k) of set partitions of [n] such that j is member of block b only if b = 1 or at least one of j-1, ..., j-k is member of a block &gt;= b-1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A287641 extends LambdaTriangle {

  /** Construct the sequence. */
  public A287641() {
    super(0, (n, k) -> RecentBlockPartitions.a(k, n - k));
  }
}
