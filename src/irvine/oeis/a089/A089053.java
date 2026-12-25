package irvine.oeis.a089;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A089053 Triangle read by rows: T(n,k) (n &gt;= 1, 1 &lt;= k &lt;= n) = number of partitions of n into exactly k powers of 2.
 * @author Gregory Morse
 */
public class A089053 extends BaseTriangle {
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (n < k) {
        return Z.ZERO;
      }
      final Z withOne = get(n - 1, k - 1);
      return (n & 1) == 0 ? withOne.add(get(n / 2, k)) : withOne;
    }
  };

  /** Construct the sequence. */
  public A089053() {
    super(0, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
