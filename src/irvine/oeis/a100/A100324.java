package irvine.oeis.a100;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.a003.A003169;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A100324 Square array, read by antidiagonals, where rows are successive self-convolutions of the top row, which equals A003169 shifted one place right.
 * @author Gregory Morse
 */
public class A100324 extends Triangle {

  private final MemorySequence mFirst = MemorySequence.cachedSequence(new A003169());

  private Z first(final int k) {
    return k == 0 ? Z.ONE : mFirst.a(k - 1);
  }

  private final MemoryFunctionInt2<Z> mValues = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return Z.ONE;
      }
      if (n == 0) {
        return first(k);
      }
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        sum = sum.add(first(k - j).multiply(get(n - 1, j)));
      }
      return sum;
    }
  };

  @Override
  public Z compute(final int n, final int k) {
    return mValues.get(n - k, k);
  }
}
