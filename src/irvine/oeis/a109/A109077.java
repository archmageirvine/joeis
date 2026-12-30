package irvine.oeis.a109;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A109077 Triangle read by rows: T(n,k) is the number of symmetric Dyck paths of semilength n and having k hills (i.e., peaks at level 1).
 * @author Gregory Morse
 */
public class A109077 extends Triangle {

  // Count first halves by endpoint and completed hills.
  private final MemoryFunctionInt3<Z> mHalf = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int h, final int k) {
      if (h < 0 || h > n || k < 0 || 2 * k + h > n) {
        return Z.ZERO;
      }
      if (n == 0) {
        return Z.ONE;
      }
      final Z sum = get(n - 1, h - 1, k).add(get(n - 1, h + 1, k));
      return h == 0 ? sum.subtract(get(n - 2, 0, k)).add(get(n - 2, 0, k - 1)) : sum;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    final Z middle = mHalf.get(n - 1, 0, k / 2);
    if ((k & 1) != 0) {
      return middle;
    }
    Z sum = Z.ZERO;
    for (int h = n & 1; h <= n; h += 2) {
      sum = sum.add(mHalf.get(n, h, k / 2));
    }
    return sum.subtract(middle);
  }
}
