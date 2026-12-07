package irvine.oeis.a287;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * Counts affine lambda terms by size and free variables.
 * @author Gregory Morse
 */
abstract class AffineLambdaTermTriangle extends BaseTriangle {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final boolean mZeroSizeVariable;
  private final List<Polynomial<Z>> mPolynomials = new ArrayList<>();

  AffineLambdaTermTriangle(final boolean zeroSizeVariable) {
    super(0, 0, 0, n -> zeroSizeVariable ? n + 2 : (n + 3) / 2);
    mZeroSizeVariable = zeroSizeVariable;
    mPolynomials.add(zeroSizeVariable ? RING.x() : RING.zero());
  }

  @Override
  protected Z compute(final int n, final int k) {
    return triangleElement(n, k);
  }

  @Override
  public Z get(final int n, final int k) {
    return triangleElement(n, k);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n < 0 || k < 0 || k >= mSizeFct.apply(n)) {
      return Z.ZERO;
    }
    while (mPolynomials.size() <= n) {
      final int j = mPolynomials.size();
      final Polynomial<Z> prev = mPolynomials.get(j - 1);
      // A variable, an application, a bound abstraction, or an unused abstraction.
      Polynomial<Z> p = RING.add(prev, RING.diff(prev));
      if (j == 1 && !mZeroSizeVariable) {
        p = RING.add(p, RING.x());
      }
      for (int i = mZeroSizeVariable ? 0 : 1; 2 * i <= j - 1; ++i) {
        final int h = j - 1 - i;
        final Polynomial<Z> prod = RING.multiply(mPolynomials.get(i), mPolynomials.get(h));
        p = RING.add(p, i == h ? prod : RING.multiply(prod, Z.TWO));
      }
      mPolynomials.add(p);
    }
    return mPolynomials.get(n).coeff(k);
  }
}
