package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficient rows of a three-term recurrence with integral linear multipliers.
 * @author Gregory Morse
 */
public class IntegralPolynomialRecurrenceTriangle extends Triangle {
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mPolynomials = new ArrayList<>();
  private final long mLinear;
  private final IntToLongFunction mConstant;
  private final IntToLongFunction mPrevious;

  /**
   * Give the first polynomial and the recurrence multipliers.
   * @param first constant coefficient of the first degree-one polynomial
   * @param linear coefficient of x multiplying the preceding polynomial
   * @param constant constant multiplier of the preceding polynomial
   * @param previous multiplier subtracted from the second preceding polynomial
   */
  protected IntegralPolynomialRecurrenceTriangle(final long first, final long linear, final IntToLongFunction constant,
                                                 final IntToLongFunction previous) {
    mLinear = linear;
    mConstant = constant;
    mPrevious = previous;
    mPolynomials.add(RING.one());
    mPolynomials.add(Polynomial.create(first, 1));
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mPolynomials.size() <= n) {
      final int j = mPolynomials.size();
      final Polynomial<Z> factor = Polynomial.create(mConstant.applyAsLong(j), mLinear);
      final Polynomial<Z> a = RING.multiply(factor, mPolynomials.get(j - 1));
      final Polynomial<Z> b = RING.multiply(mPolynomials.get(j - 2), Z.valueOf(mPrevious.applyAsLong(j)));
      mPolynomials.add(RING.subtract(a, b));
    }
    return mPolynomials.get(n).coeff(k);
  }
}
