package irvine.oeis.a329;

import irvine.oeis.base.CompositionResistanceCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329744 Triangle read by rows where T(n,k) is the number of compositions of n &gt; 0 with runs-resistance k, 0 &lt;= k &lt;= n - 1.
 * @author Gregory Morse
 */
public class A329744 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A329744() {
    super(1, 1, 0, new CompositionResistanceCounts(false)::runs);
  }
}
