package irvine.oeis.a117;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A117162 Matrix inverse of triangle A112682.
 * @author Gregory Morse
 */
public class A117162 extends LambdaTriangle {

  /** Construct the sequence. */
  public A117162() {
    super(1, 1, 1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n < k) {
          return Z.ZERO;
        }
        if (k == 1) {
          return Functions.MOBIUS.z(n);
        }
        Z sum = Z.ZERO;
        for (int d = k; d <= n; ++d) {
          if (n % d == 0) {
            final int weight = Functions.MOBIUS.i(n / d);
            if (weight != 0) {
              sum = sum.signedAdd(weight > 0, get(d - 1, k - 1));
            }
          }
        }
        return sum;
      }
    }::get);
  }
}
