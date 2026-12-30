package irvine.oeis.a369;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A369292 Array read by downward antidiagonals: A(n,k) = -A(n-1,k) + (k+1)*A(n-1,k+1) + A(n-1,k+2) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A369292 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A369292() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k + 1).multiply(k + 1).add(get(n - 1, k + 2)).subtract(get(n - 1, k));
      }
    });
  }
}
