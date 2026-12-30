package irvine.oeis.a391;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A391886 Array read by downward antidiagonals: A(n,k) = A(n-1,k) + (k+1)*A(n-1,k+1) + k*A(n-1,k-1) with A(n,0) = A(n-1,0) + A(n-1,1), A(0,k) = 1.
 * @author Gregory Morse
 */
public class A391886 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A391886() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n == 0 ? Z.ONE : get(n - 1, k).add(get(n - 1, k + 1).multiply(k + 1)).add(k == 0 ? Z.ZERO : get(n - 1, k - 1).multiply(k));
      }
    });
  }
}
