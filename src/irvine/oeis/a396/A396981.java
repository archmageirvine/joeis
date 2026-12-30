package irvine.oeis.a396;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A396981 Array read by ascending antidiagonals: A(n, k) = A(n, k-A002024(k)) + (n+A002024(k)-1) * A(n-1, k) with A(n, 0) = 0^n, A(0, k) = 1.
 * @author Gregory Morse
 */
public class A396981 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A396981() {
    super(0, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int k, final int n) {
        if (n == 0) {
          return Z.ONE;
        }
        if (k == 0) {
          return Z.ZERO;
        }
        final int j = (Functions.SQRT.i(8L * k - 7) + 1) / 2;
        return get(k - j, n).add(get(k, n - 1).multiply(n + j - 1));
      }
    });
  }
}
