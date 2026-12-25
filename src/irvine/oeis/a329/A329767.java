package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.base.CompositionResistanceCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329767 Triangle read by rows where T(n,k) is the number of binary words of length n &gt;= 0 with runs-resistance k, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A329767 extends BoundedLambdaTriangle {

  private A329767(final CompositionResistanceCounts counts) {
    super(0, 0, 0, (n, k) -> n <= 1 ? (k == 0 ? Z.ONE.shiftLeft(n) : Z.ZERO) : counts.runs(n, k - 1).multiply2());
  }

  /** Construct the sequence. */
  public A329767() {
    this(new CompositionResistanceCounts(false));
  }
}
