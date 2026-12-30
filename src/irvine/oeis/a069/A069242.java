package irvine.oeis.a069;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A069242 Numerators of coefficients in Airy-type asymptotic expansion.
 * @author Gregory Morse
 */
public class A069242 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Polynomial<Q> mXi = RING.empty();
  private final boolean mAlpha;
  private final boolean mNumerator;
  private int mN;

  protected A069242(final boolean alpha, final boolean numerator) {
    mAlpha = alpha;
    mNumerator = numerator;
    mN = alpha ? 2 : 1;
    mXi.add(Q.ONE);
  }

  /** Construct the sequence. */
  public A069242() {
    this(false, true);
  }

  @Override
  public Z next() {
    // Vidunas and Temme, arXiv:math/0103184, (19) and p. 12.
    // With x = eta and y = sqrt(x) coth(theta),
    // 2 x y' = y - (y^2 - x)^2, y(0) = 1.
    ++mN;
    while (mXi.size() <= mN) {
      final int k = mXi.size();
      final Polynomial<Q> diff = RING.subtract(RING.pow(mXi, 2, k), RING.x());
      mXi.add(RING.pow(diff, 2, k).coeff(k).negate().divide(2L * k + 3));
    }
    final Polynomial<Q> cube = RING.pow(mXi, 3, mN);
    final Q beta = cube.coeff(mN).multiply(5).subtract(mXi.coeff(mN - 1).multiply(6));
    final Q value;
    if (mAlpha) {
      final Polynomial<Q> square = RING.pow(mXi, 2, mN);
      value = RING.pow(cube, 2, mN).coeff(mN).multiply(385)
        .subtract(RING.pow(square, 2, mN).coeff(mN - 1).multiply(924))
        .add(square.coeff(mN - 2).multiply(684))
        .add(beta.multiply(14)).subtract(mN == 3 ? 143 : 0).divide(4608);
    } else {
      value = beta.divide(48);
    }
    return mNumerator ? value.num() : value.den();
  }
}
