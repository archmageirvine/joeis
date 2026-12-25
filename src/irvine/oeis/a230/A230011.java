package irvine.oeis.a230;

import irvine.math.MemoryFunction1;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A230011 Numerators of sum of rows of the inverse of the triangle of Euler polynomial coefficients P(0,x)=1, 2P(n,x)=(1+x)*[(1+x)^(n-1)+x^(n-1)].
 * @author Gregory Morse
 */
public class A230011 extends Sequence0 {
  private final MemoryFunction1<Q> mSums = new MemoryFunction1<>() {
    @Override
    protected Q compute(final int n) {
      Q sum = Q.ONE;
      for (int k = 0; k < n; ++k) {
        final Z coefficient = Binomial.binomial(n, k).add(k == n - 1 ? 1 : 0);
        sum = sum.subtract(get(k).multiply(new Q(coefficient, Z.TWO)));
      }
      return sum;
    }
  };

  private int mN = -1;

  @Override
  public Z next() {
    return mSums.get(++mN).num();
  }
}
