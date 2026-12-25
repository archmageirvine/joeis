package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Triangles with row polynomials obtained by convolution of two radical series.
 * @author Gregory Morse
 */
public class EvaluatedSeriesTriangle extends Triangle {

  private final int mValue;
  private final int mScale;
  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mC = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mProducts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int p, final int k) {
      if (k == 0) {
        return Z.ONE;
      }
      prepare(k);
      if (p == 0) {
        return mB.get(k);
      }
      Z total = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        total = total.add(mC.get(j).multiply(get(p - 1, k - j)));
      }
      return total;
    }
  };

  /**
   * Construct the triangle evaluated at 1/scale.
   * @param value exponential base of the row evaluations
   * @param scale reciprocal of the evaluation point
   */
  protected EvaluatedSeriesTriangle(final int value, final int scale) {
    mValue = value;
    mScale = scale;
    mB.add(Z.ONE);
    mC.add(Z.ONE);
  }

  private void prepare(final int n) {
    while (mB.size() <= n) {
      final int j = mB.size();
      final long t = mScale * ((long) mValue * j - 1);
      mB.add(mB.get(j - 1).multiply(t).divide(j));
      mC.add(mC.get(j - 1).multiply(t).divide(j + 1));
    }
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mProducts.get(n - k, k);
  }
}
