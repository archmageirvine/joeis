package irvine.oeis.a123;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A123158 Square array related to Bell numbers read by antidiagonals.
 * @author Gregory Morse
 */
public class A123158 extends Triangle {

  private final MemoryFunctionInt2<Z> mValues = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      final Z v = get(n - 1, k + 1).multiply((k & 1) == 1 ? (k + 1L) / 2 : 1);
      return k == 0 ? v : v.add(get(n, k - 1));
    }
  };

  @Override
  public Z compute(final int n, final int k) {
    return mValues.get(n - k, k);
  }
}
