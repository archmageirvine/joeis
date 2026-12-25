package irvine.oeis.a329;

import irvine.oeis.base.CompositionResistanceCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329746 Triangle read by rows where T(n,k) is the number of integer partitions of n &gt; 0 with runs-resistance k, 0 &lt;= k &lt;= n - 1.
 * @author Gregory Morse
 */
public class A329746 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A329746() {
    super(1, 1, 0, new CompositionResistanceCounts(true)::runs);
  }
}
