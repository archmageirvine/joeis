package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A372307 Square array read by antidiagonals: T(n,k) is the number of derangements of a multiset comprising n repeats of a k-element set.
 * @author Gregory Morse
 */
public class A372307 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mDiagonal = -1;
  private int mN = 0;

  /**
   * Count multiset derangements by rook inclusion-exclusion.
   * @param n number of copies of each symbol
   * @param k number of distinct symbols
   * @return the count
   */
  public static Z count(final int n, final int k) {
    final Polynomial<Z> rook = RING.empty();
    for (int j = 0; j <= n; ++j) {
      rook.add(Binomial.binomial(n, j).square().multiply(Functions.FACTORIAL.z(j)));
    }
    final Polynomial<Z> p = RING.pow(rook, k);
    Z sum = Z.ZERO;
    for (int j = 0; j <= n * k; ++j) {
      sum = sum.multiply(n * k - j + 1);
      sum = (j & 1) == 0 ? sum.add(p.coeff(j)) : sum.subtract(p.coeff(j));
    }
    return sum.divide(Functions.FACTORIAL.z(n).pow(k));
  }

  @Override
  public Z next() {
    if (++mN > mDiagonal) {
      ++mDiagonal;
      mN = 0;
    }
    return count(mN, mDiagonal - mN);
  }
}
