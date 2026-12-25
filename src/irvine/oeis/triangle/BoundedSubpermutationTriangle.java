package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Subpermutations counted by a bound on component size.
 * @author Gregory Morse
 */
public class BoundedSubpermutationTriangle extends Triangle {

  private final boolean mFixedPoints;
  private final boolean mExact;
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0 || k == 0) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= Math.min(n, k); ++j) {
        final Z paths = Functions.FACTORIAL.z(j);
        final Z components = mFixedPoints || j > 1 ? paths.add(Functions.FACTORIAL.z(j - 1)) : paths;
        total = total.add(Binomial.binomial(n - 1, j - 1).multiply(components).multiply(get(n - j, k)));
      }
      return total;
    }
  };

  /**
   * Choose the allowed components and whether the bound is attained.
   * @param fixedPoints true to allow cyclic components of size one
   * @param exact true to require a component of size k
   */
  protected BoundedSubpermutationTriangle(final boolean fixedPoints, final boolean exact) {
    mFixedPoints = fixedPoints;
    mExact = exact;
  }

  @Override
  public Z compute(final int n, final int k) {
    final Z count = mCounts.get(n, k);
    return mExact && k > 0 ? count.subtract(mCounts.get(n, k - 1)) : count;
  }
}
