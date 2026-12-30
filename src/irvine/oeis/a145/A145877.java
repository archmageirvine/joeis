package irvine.oeis.a145;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A145877 Triangle read by rows: T(n,k) is the number of permutations of [n] for which the shortest cycle length is k (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A145877 extends BaseTriangle {

  private final MemoryFunction2<Integer, Z> mCounts = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n == 0) {
        return Z.ONE;
      }
      if (n < k) {
        return Z.ZERO;
      }
      // Insert n in an existing cycle, or create a cycle of size k containing n.
      return get(n - 1, k).multiply(n - 1).add(Functions.FALLING_FACTORIAL.z(n - 1, k - 1).multiply(get(n - k, k)));
    }
  };

  /** Construct the sequence. */
  public A145877() {
    super(1, 1, 1);
  }

  /**
   * Count permutations with no cycle shorter than k.
   * @param n number of symbols
   * @param k minimum cycle length
   * @return number of permutations
   */
  public Z atLeast(final int n, final int k) {
    return mCounts.get(n, k);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return atLeast(n, k).subtract(atLeast(n, k + 1));
  }
}
