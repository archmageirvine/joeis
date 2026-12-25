package irvine.oeis.a347;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A347147 Square array read by antidiagonals: T(n,k) is the number of rook paths from (1,1) to (n,k) if the rook may travel 1 to i squares along rank or file i, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A347147 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A347147() {
    super(1, 1, 1, -1);
  }

  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 1 || k == 1) {
        return Z.ONE;
      }
      if (n > k) {
        return get(k, n);
      }
      Z result = Z.ZERO;
      for (int j = 1; j <= Math.min(n - 1, k); ++j) {
        result = result.add(get(n - j, k));
      }
      for (int j = 1; j <= Math.min(k - 1, n); ++j) {
        result = result.add(get(n, k - j));
      }
      return result;
    }
  };

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
