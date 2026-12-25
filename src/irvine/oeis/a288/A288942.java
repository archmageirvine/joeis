package irvine.oeis.a288;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.PlaneTreeDegreeCounts;

/**
 * A288942 Number A(n,k) of ordered rooted trees with n non-root nodes and all outdegrees &lt;= k; square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A288942 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A288942() {
    super(0, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        return PlaneTreeDegreeCounts.atMost(n, k);
      }
    });
  }
}
