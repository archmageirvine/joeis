package irvine.oeis.a000;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A000270 For n &gt;= 2, a(n) = b(n+1)+b(n)+b(n-1), where the b(i) are the m\u00e9nage numbers A000179; a(0)=a(1)=1.
 * @author Sean A. Irvine
 */
public class A000270 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Expand (1-x)*x^k/(1+x)^(2k+1).
    Z sum = Z.ZERO;
    Z fact = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      fact = fact.multiply(k);
      final Z coeff = Binomial.binomial(mN + k, 2 * k).add(Binomial.binomial(mN + k - 1, 2 * k));
      sum = sum.signedAdd(((mN - k) & 1) == 0, coeff.multiply(fact).multiply(k));
    }
    return sum;
  }
}
