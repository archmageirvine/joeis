package irvine.oeis.gf;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a126.A126444;

/**
 * Factorial-scaled coefficients of coupled row EGFs R(r,x) and S(r,x).
 * @author Gregory Morse
 */
public final class CoupledRowEgfs {
  private final DirectSequence mBinaryBase = DirectSequence.create(new A126444());
  private final MemoryFunctionInt2<Z> mBinary = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int row, final int n) {
      if (n == 0) {
        return Z.ONE;
      }
      if (row == 1) {
        return mBinaryBase.a(n);
      }
      Z total = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        total = total.add(Binomial.binomial(n - 1, k).multiply(mBinaryBase.a(k))
          .multiply(get(row, n - 1 - k)).shiftLeft(Math.multiplyExact(row, k)));
      }
      return total;
    }
  };
  private final MemoryFunctionInt2<Z> mR = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int row, final int n) {
      return n == 0 ? Z.ONE : coefficient(this, row, n - 1).multiply(row);
    }
  };
  private final MemoryFunctionInt2<Z> mS = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int row, final int n) {
      return n == 0 ? Z.ONE : coefficient(this, row, n - 1);
    }
  };

  private Z coefficient(final MemoryFunctionInt2<Z> f, final int row, final int n) {
    Z total = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      total = total.add(Binomial.binomial(n, k).multiply(f.get(row, k)).multiply(mR.get(row + 1, n - k)));
    }
    return total;
  }

  /**
   * Retrieve the factorial-scaled coefficient of the selected array.
   * @param rooted whether to return the S array, where R(r,x) = S(r,x)^r
   * @param row row index
   * @param n coefficient index
   * @return the coefficient multiplied by n!
   */
  public Z get(final boolean rooted, final int row, final int n) {
    return (rooted ? mS : mR).get(row, n);
  }

  /**
   * Retrieve the factorial-scaled coefficient of the variant with powers of two.
   * @param row row index
   * @param n coefficient index
   * @return the coefficient multiplied by n!
   */
  public Z binary(final int row, final int n) {
    return mBinary.get(row, n);
  }
}
