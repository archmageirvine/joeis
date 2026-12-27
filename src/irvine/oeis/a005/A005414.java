package irvine.oeis.a005;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005414 Feynman diagrams of order 2n with vertex skeletons.
 * @author Gregory Morse
 */
public class A005414 extends Sequence1 {

  private final Polynomial<Z> mY = Polynomial.create(Z.ZERO);
  private final Polynomial<Z> mY2 = Polynomial.create(Z.ZERO);
  private final Polynomial<Z> mY3 = Polynomial.create(Z.ZERO);
  private final Polynomial<Z> mY4 = Polynomial.create(Z.ZERO);
  private int mN = 0;

  private void append(final Polynomial<Z> a, final Polynomial<Z> b, final Polynomial<Z> result) {
    Z sum = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      sum = sum.add(a.coeff(k).multiply(b.coeff(mN - k)));
    }
    result.add(sum);
  }

  @Override
  public Z next() {
    // Collect [x^(2n)] in Coserea's differential equation using x (y^k)' = k x y^(k-1) y'.
    final long n = ++mN;
    append(mY, mY, mY2);
    append(mY2, mY, mY3);
    append(mY2, mY2, mY4);
    final Z term = Z.valueOf(n <= 2 ? 1 : n == 3 ? 2 : 0)
      .subtract(mY.coeff(mN - 1).multiply(3))
      .add(mY.coeff(mN - 2).multiply(n - 3))
      .subtract(mY.coeff(mN - 3).multiply(n + 5))
      .add(mY2.coeff(mN).multiply(n + 1))
      .add(mY2.coeff(mN - 1).multiply(3 * (n + 1))
        .subtract(mY2.coeff(mN - 2).multiply(3 * n))
        .add(mY2.coeff(mN - 3).multiply(3 * (n + 5))).divide2())
      .subtract(mY3.coeff(mN - 1).multiply(n))
      .add(mY3.coeff(mN - 2).multiply(n + 3))
      .subtract(mY3.coeff(mN - 3).multiply(n + 5))
      .add(mY4.coeff(mN - 3).multiply(n + 5).subtract(mY4.coeff(mN - 2).multiply(n + 6)).divide(4));
    mY.add(term);
    return term;
  }
}
