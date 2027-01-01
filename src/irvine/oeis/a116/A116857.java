package irvine.oeis.a116;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A116857 Triangle read by rows: T(n,k) is the number of partitions of n into distinct odd parts, the largest of which is k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116857 extends BaseTriangle {

  /** Construct the sequence. */
  public A116857() {
    super(1, 1, 1, n -> n | 1);
  }

  private final MemoryFunction2<Integer, Z> mCount = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n <= 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k < 1 ? Z.ZERO : get(n, k - 2).add(get(n - k, k - 2));
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    return (k & 1) == 0 ? Z.ZERO : mCount.get(n - k, k - 2);
  }
}
