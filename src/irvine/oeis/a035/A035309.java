package irvine.oeis.a035;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A035309 Triangle read by rows giving number of ways to glue sides of a 2n-gon so as to produce a surface of genus g.
 * @author Sean A. Irvine
 */
public class A035309 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  // Harer-Zagier recurrence.
  private final MemoryFunction2<Integer, Z> mCounts = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer g) {
      if (g < 0 || 2 * g > n) {
        return Z.ZERO;
      }
      if (n == 0) {
        return Z.ONE;
      }
      final Z same = get(n - 1, g).multiply2();
      final Z lower = get(n - 2, g - 1).multiply(n - 1).multiply(2L * n - 3);
      return same.add(lower).multiply(2L * n - 1).divide(n + 1);
    }
  };

  protected Z t(final int n, final int g) {
    return mCounts.get(n, g);
  }

  @Override
  public Z next() {
    if (++mM >= (mN + 2) / 2) {
      ++mN;
      mM = 0;
    }
    return t(mN, mM);
  }
}
