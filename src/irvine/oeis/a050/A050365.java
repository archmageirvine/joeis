package irvine.oeis.a050;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050365 a(n) is the number of ways to write n as an identity mterm, where an identity mterm is an unordered sum which is either 2, or 1 + an unordered product of distinct identity mterms.
 * @author Sean A. Irvine
 */
public class A050365 extends CachedSequence {

  private int mNext = 2;

  /** Construct the sequence. */
  public A050365() {
    super(2);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // Fill the prefix iteratively even on a large first request.
    while (mNext < n) {
      a(mNext);
      ++mNext;
    }
    if (n == 2) {
      return Z.ONE;
    }
    // Differentiate the Dirichlet product with respect to the exponent
    // of a prime p dividing m. Each factor contributes alternating powers.
    final int m = n - 1;
    final FactorSequence fs = Jaguar.factor(m);
    final int p = fs.toZArray()[0].intValueExact();
    Z sum = Z.ZERO;
    for (final Z d : fs.divisors()) {
      final int k = d.intValueExact();
      if (k % p == 0) {
        int v = 0;
        for (int t = k; t % p == 0; t /= p) {
          ++v;
        }
        Z term = a(k).multiply(v);
        for (int t = m; t % k == 0; t /= k) {
          sum = sum.add(term.multiply(a(t / k + 1)));
          term = term.negate();
        }
      }
    }
    return sum.divide(fs.getExponent(Z.valueOf(p)));
  }
}
