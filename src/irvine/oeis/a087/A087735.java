package irvine.oeis.a087;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087735 Array read by antidiagonals: T(n,k) = o(n,k), where o(,) is a binary operation arising from counting the elements that are sums of m squares in a field of characteristic not equal to 2.
 * @author Sean A. Irvine
 */
public class A087735 extends Sequence1 {

  private int mN = 0;
  private int mK = -1;
  private final MemoryFunctionInt2<Z> mB = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int m) {
      if (n == 1) {
        return Z.valueOf(m);
      }
      if (m == 1) {
        return Z.valueOf(n);
      }
      if ((n & 1) == 0) {
        if ((m & 1) == 0) {
          return get(n / 2, m / 2).multiply2();
        } else {
          return get(n / 2, (m + 1) / 2).multiply2();
        }
      } else {
        if ((m & 1) == 0) {
          return get((n + 1) / 2, m / 2).multiply2();
        } else {
          return get((n + 1) / 2, (m + 1) / 2).multiply2().subtract(Binomial.binomial((n + 1) / 2 + (m + 1) / 2 - 2, (n + 1) / 2 - 1, 2));
        }
      }
    }
  };

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return mB.get(mN - mK + 1, mK + 1);
  }
}

