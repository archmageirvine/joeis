package irvine.oeis.a213;

import irvine.oeis.PartitionPartWeights;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A213191 Total sum A(n,k) of k-th powers of parts in all partitions of n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A213191 extends LambdaTriangle {

  /** Construct the sequence. */
  public A213191() {
    super(0, (n, k) -> PartitionPartWeights.powerSum(k, n - k));
  }
}
