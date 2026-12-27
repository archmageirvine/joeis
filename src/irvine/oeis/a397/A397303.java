package irvine.oeis.a397;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A397303 Triangle read by rows: T(n,k) is the number of cyclic permutations of [n] whose longest ascending run is length k, n &gt;= k &gt;= 1.
 * @author Gregory Morse
 */
public class A397303 extends BaseTriangle {

  /** Construct the sequence. */
  public A397303() {
    super(1, 1, 1);
  }

  // With runs bounded by k the cycle EGF is -log(G), where G is the
  // exponential transform of (1-x)/(1-x^(k+1)). Use G times its logarithmic derivative.
  private final MemoryFunctionInt2<Z> mBounded = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return Z.ZERO;
      }
      final int r = n % (k + 1);
      Z sum = r == 1 ? Z.ONE : r == 0 ? Z.NEG_ONE : Z.ZERO;
      for (int j = 1; j < n; j += k + 1) {
        sum = sum.add(Binomial.binomial(n - 1, j).multiply(get(n - j, k)));
      }
      for (int j = k + 1; j < n; j += k + 1) {
        sum = sum.subtract(Binomial.binomial(n - 1, j).multiply(get(n - j, k)));
      }
      return sum;
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    return mBounded.get(n, k).subtract(mBounded.get(n, k - 1));
  }
}
