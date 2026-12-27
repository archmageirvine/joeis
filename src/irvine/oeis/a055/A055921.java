package irvine.oeis.a055;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A055921 Array giving susceptibility of 2-dimensional Ising model for 1 particle excitation (read by antidiagonals).
 * @author Sean A. Irvine
 */
public class A055921 extends Sequence0 {

  /* A(x, y)=(1-x^2)*(1-y^2)/(1-x-y-xy)^2 * (1 - 16*x^2*y^2/((1-x^2)^2*(1-y^2)^2))^(1/4) */

  private int mN = -1;
  private int mM = 0;

  // Coefficient of x^(2i) in x^(2k) (1-x^2)^(1-2k).
  private Z factor(final int i, final int k) {
    if (k == 0) {
      return i == 0 ? Z.ONE : i == 1 ? Z.NEG_ONE : Z.ZERO;
    }
    return Binomial.binomial(i + k - 2, i - k);
  }

  private Z numerator(final int i, final int j) {
    if (((i | j) & 1) != 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    Z weight = Z.ONE;
    for (int k = 0; k <= Math.min(i, j) / 2; ++k) {
      sum = sum.add(weight.multiply(factor(i / 2, k)).multiply(factor(j / 2, k)));
      // Successive coefficients of (1-16z)^(1/4).
      weight = weight.multiply(16L * k - 4).divide(k + 1);
    }
    return sum;
  }

  // Divide by (1-x-y-xy)^2.
  private final MemoryFunctionInt2<Z> mA = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int i, final int j) {
      if (i < 0 || j < 0) {
        return Z.ZERO;
      }
      return numerator(i, j).add(get(i - 1, j).add(get(i, j - 1)).multiply2())
        .subtract(get(i - 2, j)).subtract(get(i, j - 2))
        .subtract(get(i - 2, j - 1).add(get(i - 1, j - 2)).multiply2())
        .subtract(get(i - 2, j - 2));
    }
  };

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return mA.get(mM, mN - mM);
  }
}
