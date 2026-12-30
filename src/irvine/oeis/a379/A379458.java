package irvine.oeis.a379;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A379458 Array read by downward antidiagonals: A(n,k) = A(n-1,k+1) + 2*(k+1)!*Sum_{j=0..k} A(n-1,j)/j! with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A379458 extends AntidiagonalSequence {

  /**
   * Construct the array.
   * @param factorial use twice the shifted factorial for the initial row
   */
  protected A379458(final boolean factorial) {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return factorial ? Functions.FACTORIAL.z(k + 1).multiply2() : Z.ONE;
        }
        Z sum = Z.ZERO;
        for (int j = 0; j <= k; ++j) {
          sum = sum.multiply(j).add(get(n - 1, j));
        }
        return get(n - 1, k + 1).add(sum.multiply(2L * (k + 1)));
      }
    });
  }

  /** Construct the sequence. */
  public A379458() {
    this(false);
  }
}
