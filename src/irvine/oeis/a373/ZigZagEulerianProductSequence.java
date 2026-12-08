package irvine.oeis.a373;

import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a205.A205497;
import irvine.oeis.triangle.BaseTriangle;

/** Products of zig-zag Eulerian polynomials and a second polynomial family. */
class ZigZagEulerianProductSequence extends BaseTriangle {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final A205497 mZigZag = new A205497();
  private final IntFunction<Polynomial<Z>> mFactor;
  private int mComputed = -1;
  private Polynomial<Z> mCurrent;

  ZigZagEulerianProductSequence(final IntUnaryOperator degree, final IntFunction<Polynomial<Z>> factor) {
    super(0, 0, 0, n -> Math.max(0, n - 2) + degree.applyAsInt(n) + 1);
    mFactor = factor;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (mComputed != n) {
      mCurrent = n == 0 ? RING.one() : RING.multiply(mZigZag.polynomial(n), mFactor.apply(n));
      mComputed = n;
    }
    return mCurrent.coeff(k);
  }

  static Polynomial<Z> factor(final int degree, final IntFunction<Z> coefficient) {
    final Z[] row = new Z[degree + 1];
    for (int k = 0; k <= degree; ++k) {
      row[k] = coefficient.apply(k);
    }
    return Polynomial.create(row);
  }
}
