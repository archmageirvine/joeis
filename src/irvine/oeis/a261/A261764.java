package irvine.oeis.a261;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A261764 Triangle read by rows: T(n,k) is the number of nilpotent subpermutations on an n-set, each of nilpotency index less than or equal to k.
 * @author Gregory Morse
 */
public class A261764 extends Triangle {

  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= Math.min(n, k); ++j) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(Functions.FACTORIAL.z(j)).multiply(get(n - j, k)));
      }
      return sum;
    }
  };

  @Override
  public Z compute(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
