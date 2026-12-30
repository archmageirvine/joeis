package irvine.oeis.a125;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A125226 Array, read by antidiagonals, where A(1,1) = A(1,2) = A(2,1) = A(2,2) = 1, A(n,k) = 0 if n&lt;1 or k&lt;1, otherwise A(n,k) = A(n-2,k-2) + A(n-1,k-2) + A(n-2,k-1) + A(n-1,k-1).
 * @author Gregory Morse
 */
public class A125226 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A125226() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n < 1 || k < 1) {
          return Z.ZERO;
        }
        return n <= 2 && k <= 2 ? Z.ONE : get(n - 2, k - 2).add(get(n - 1, k - 2)).add(get(n - 2, k - 1)).add(get(n - 1, k - 1));
      }
    });
  }
}
