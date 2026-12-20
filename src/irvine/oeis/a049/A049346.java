package irvine.oeis.a049;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A049346 Coefficient of x^(-n) in expansion of continued fraction 0, x, x^2, x^3, x^4, ... .
 * @author Sean A. Irvine
 */
public class A049346 extends Sequence0 {

  private int mN = -1;
  private final MemoryFunctionInt2<Z> mF = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int k, final int n) {
      // F_k = x^k/(1+x^k*F_{k+1}).
      Z t = n == k ? Z.ONE : Z.ZERO;
      for (int j = k; j + k + 1 <= n - k; ++j) {
        t = t.subtract(get(k, j).multiply(get(k + 1, n - k - j)));
      }
      return t;
    }
  };

  @Override
  public Z next() {
    return mF.get(1, ++mN);
  }
}
