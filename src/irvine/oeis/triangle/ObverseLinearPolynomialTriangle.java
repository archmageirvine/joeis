package irvine.oeis.triangle;

import java.util.function.IntFunction;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficient rows of obverse convolutions of two polynomial sequences.
 * @author Gregory Morse
 */
public class ObverseLinearPolynomialTriangle extends BaseTriangle {
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final IntFunction<Polynomial<Z>> mLeft;
  private final IntFunction<Polynomial<Z>> mRight;
  private Polynomial<Z> mCoefficients;
  private int mCachedRow = -1;

  /**
   * Define the input polynomials.
   * @param left first input
   * @param right second input
   */
  protected ObverseLinearPolynomialTriangle(final IntFunction<Polynomial<Z>> left, final IntFunction<Polynomial<Z>> right) {
    super(1, 0, 0, n -> n + 2);
    mLeft = left;
    mRight = right;
  }

  /**
   * Create a linear polynomial from its coefficients.
   * @param constant constant coefficient
   * @param linear linear coefficient
   * @return the polynomial
   */
  protected static Polynomial<Z> linear(final Z constant, final Z linear) {
    return Polynomial.create(constant, linear);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n != mCachedRow) {
      mCoefficients = RING.one();
      for (int j = 0; j <= n; ++j) {
        mCoefficients = RING.multiply(mCoefficients, RING.add(mLeft.apply(j), mRight.apply(n - j)));
      }
      mCachedRow = n;
    }
    return mCoefficients.coeff(k);
  }
}
