package irvine.oeis.a259;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A259094 From the Lecture Hall Theorem: array read by antidiagonals: T(n,k) = number of partitions of n into odd parts of size &lt; 2k.
 * @author Gregory Morse
 */
public class A259094 extends BaseTriangle {

  /** Construct the sequence. */
  public A259094() {
    super(1, 0, 0);
  }

  private final MemoryFunction2<Integer, Z> mCount = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n <= 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k == 0 ? Z.ZERO : get(n, k - 1).add(get(n - 2 * k + 1, k));
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCount.get(k, n - k + 1);
  }
}
