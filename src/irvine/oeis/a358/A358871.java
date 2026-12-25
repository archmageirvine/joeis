package irvine.oeis.a358;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A358871 Square array A(n, k), n, k &gt;= 0, read by antidiagonals: A(0, 0) = 0, A(0, 1) = A(1, 0) = 1, A(1, 1) = 2, for n, k &gt;= 0, A(2*n, 2*k) = A(n, k), A(2*n, 2*k+1) = A(n, k) + A(n, k+1), A(2*n+1, 2*k) = A(n, k) + A(n+1, k), A(2*n+1, 2*k+1) = A(n+1, k+(1+(-1)^(n+k))/2) + A(n, k+(1-(-1)^(n+k))/2).
 * @author Gregory Morse
 */
public class A358871 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A358871() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n <= 1 && k <= 1) {
          return Z.valueOf(n + k);
        }
        final int p = n / 2;
        final int q = k / 2;
        if ((n & 1) == 0) {
          return (k & 1) == 0 ? get(p, q) : get(p, q).add(get(p, q + 1));
        }
        if ((k & 1) == 0) {
          return get(p, q).add(get(p + 1, q));
        }
        final int s = (p + q) & 1;
        return get(p + 1, q + 1 - s).add(get(p, q + s));
      }
    });
  }
}
