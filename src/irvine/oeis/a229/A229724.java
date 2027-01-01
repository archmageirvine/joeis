package irvine.oeis.a229;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A229724 Triangular array read by rows: T(n,k) is the number of partitions of n in which the greatest odd part is equal to 2k-1; n &gt;= 1, 1 &lt;= k &lt;= ceiling(n/2).
 * @author Gregory Morse
 */
public class A229724 extends BaseTriangle {

  /** Construct the sequence. */
  public A229724() {
    super(1, 1, 1, n -> n / 2 + 1);
  }

  private final MemoryFunction2<Integer, Z> mCount = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n <= 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k == 0 ? ((n & 1) == 0 ? Functions.PARTITIONS.z(n / 2) : Z.ZERO) : get(n, k - 1).add(get(n - 2 * k + 1, k));
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCount.get(n - 2 * k + 1, k);
  }
}
