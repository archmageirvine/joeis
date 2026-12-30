package irvine.oeis.a369;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A369527 Array read by downward antidiagonals: A(n,k) = (k+1)^2*A(n-1,k) + A(n-1,k+1) with A(0,k) = 1, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A369527 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A369527() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k).multiply(k + 1L).multiply(k + 1L).add(get(n - 1, k + 1));
      }
    });
  }
}
