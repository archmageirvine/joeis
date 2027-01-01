package irvine.oeis.a096;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A096144 Triangle T(n,k) = number of partitions of n in which the least part occurs exactly k times, k=1..n.
 * @author Gregory Morse
 */
public class A096144 extends BaseTriangle {

  /** Construct the sequence. */
  public A096144() {
    super(1, 1, 1);
  }

  private final MemoryFunction2<Integer, Z> mCount = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n <= 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k > n ? Z.ZERO : get(n, k + 1).add(get(n - k, k));
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 1; j <= n / k; ++j) {
      sum = sum.add(mCount.get(n - j * k, j + 1));
    }
    return sum;
  }
}
