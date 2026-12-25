package irvine.oeis.a329;

import irvine.oeis.base.CompositionResistanceCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329750 Triangle read by rows where T(n,k) is the number of compositions of n &gt;= 1 with runs-resistance n - k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A329750 extends BoundedLambdaTriangle {

  private A329750(final CompositionResistanceCounts counts) {
    super(1, 1, 1, (n, k) -> counts.runs(n, n - k));
  }

  /** Construct the sequence. */
  public A329750() {
    this(new CompositionResistanceCounts(false));
  }
}
