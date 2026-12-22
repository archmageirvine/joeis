package irvine.oeis.a222;

import irvine.oeis.PartitionPartWeights;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A222730 Total sum T(n,k) of parts &lt;= n of multiplicity k in all partitions of n; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A222730 extends LambdaTriangle {

  /** Construct the sequence. */
  public A222730() {
    super(0, PartitionPartWeights::multiplicitySum);
  }
}
