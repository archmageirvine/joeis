package irvine.oeis.a035;

import irvine.math.MemoryFunction2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A035049 E.g.f. satisfies A(x) = x*(1+A(A(x))), A(0)=0.
 * @author Sean A. Irvine
 */
public class A035049 extends CachedSequence {

  // After Alois P. Heinz

  private final MemoryFunction2<Integer, Z> mF = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer m) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(a(j).multiply(m).multiply(get(n - j, m - 1)).multiply(Binomial.binomial(n - 1, j - 1)));
      }
      return sum;
    }
  };

  /** Construct the sequence. */
  public A035049() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return mF.get(n - 1, n);
  }
}
