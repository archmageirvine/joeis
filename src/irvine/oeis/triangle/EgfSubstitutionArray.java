package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.function.IntFunction;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.transform.BellMatrixTransformSequence;

/**
 * An array with column k giving the EGF obtained by repeated substitution.
 * @author Gregory Morse
 */
public class EgfSubstitutionArray extends UpperLeftTriangle {

  private final ArrayList<Z> mInner = new ArrayList<>();
  private final BellMatrixTransformSequence mBell = new BellMatrixTransformSequence(mInner);
  private final MemoryFunctionInt2<Z> mCoefficients;

  /**
   * Construct the array with column k giving f(g composed with itself k-col0 times).
   * @param offset sequence offset
   * @param row0 first row
   * @param col0 first column
   * @param inner the EGF g with zero constant term, beginning at degree 1
   * @param outer factorial-scaled coefficients of the EGF f
   */
  protected EgfSubstitutionArray(final int offset, final int row0, final int col0, final Sequence inner, final IntFunction<Z> outer) {
    super(offset, row0, col0, -1);
    mCoefficients = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == col0 || n == 0) {
          return outer.apply(n);
        }
        while (mInner.size() < n) {
          mInner.add(inner.next());
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          sum = sum.add(mBell.get(n, j).multiply(get(j, k - 1)));
        }
        return sum;
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCoefficients.get(n, k);
  }
}
