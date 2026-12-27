package irvine.oeis.a014;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A014267 Number of rooted trees on n nodes with forbidden limbs.
 * @author Sean A. Irvine
 */
public class A014267 extends Sequence0 {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> NUM = Polynomial.create(0, 1, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 1);
  protected int mN = -1;
  protected Polynomial<Z> mB = Polynomial.create(0, 1);

  protected int mul() {
    return 1;
  }

  protected Polynomial<Z> numerator() {
    return NUM;
  }

  // B(x) = numerator(x) * product (1-x^k)^(-mul() * [x^k]B).
  private final Polynomial<Z> mProduct = Polynomial.create(1);
  private final EulerTransform mEuler = new EulerTransform() {
    @Override
    protected Z advance() {
      return mB.coeff(mN).multiply(mul());
    }
  };

  Z unrooted() {
    final Z pairs = RING.pow(mB, 2, mN).coeff(mN);
    final Z diagonal = (mN & 1) == 0 ? mB.coeff(mN / 2) : Z.ZERO;
    return mB.coeff(mN).subtract(pairs.subtract(diagonal).divide2());
  }

  @Override
  public Z next() {
    if (++mN >= 2) {
      mProduct.add(mEuler.next());
      mB.add(RING.multiply(numerator(), mProduct, mN).coeff(mN));
    }
    return mB.coeff(mN);
  }
}
