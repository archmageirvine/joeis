package irvine.oeis.a079;

import irvine.factor.prime.Fast;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A079159 {a(n)} = sequence of smallest positive integers such that sqrt(1 + Sum_{n&gt;=1} a(n)*p_n*x^n) = A079160(x), a power series also having positive integer coefficients, where p_n is the n-th prime.
 * @author Sean A. Irvine
 */
public class A079159 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final Polynomial<Z> mRoot = Polynomial.create(1);
  private long mP = 0;

  protected Z select(final long p, final long k, final Q s) {
    return Z.valueOf(k);
  }

  @Override
  public Z next() {
    if (mP == 0) {
      mP = 1;
      return Z.ONE;
    }
    mP = mPrime.nextPrime(mP);
    // p*k = 2*b(n) + [x^n] (b(1)*x + ... + b(n-1)*x^(n-1))^2.
    final int n = mRoot.size();
    Z sum = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      sum = sum.add(mRoot.get(j).multiply(mRoot.get(n - j)));
    }
    long k = sum.divide(mP).longValueExact() + 1;
    if (((k * mP) & 1) != sum.mod(2)) {
      ++k;
    }
    final Z b = Z.valueOf(k).multiply(mP).subtract(sum).divide2();
    mRoot.add(b);
    return select(mP, k, new Q(b));
  }
}
