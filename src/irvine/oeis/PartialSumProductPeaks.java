package irvine.oeis;

import java.util.Collections;
import java.util.function.IntUnaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficient peaks of the product of successive partial sums of a series of monomials.
 * @author Gregory Morse
 */
public class PartialSumProductPeaks extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final IntUnaryOperator mDegree;
  private final IntUnaryOperator mCoefficient;
  private Polynomial<Z> mFactor;
  protected Polynomial<Z> mProduct = RING.one();
  private int mN = -1;

  /**
   * Construct the sequence, starting with the empty product.
   * @param offset first sequence index
   * @param constant constant term in each partial sum
   * @param degree exponent of the k-th monomial, for k starting at 1
   * @param coefficient coefficient of the k-th monomial
   */
  protected PartialSumProductPeaks(final int offset, final int constant, final IntUnaryOperator degree, final IntUnaryOperator coefficient) {
    super(offset);
    mFactor = Polynomial.create(constant);
    mDegree = degree;
    mCoefficient = coefficient;
  }

  @Override
  public Z next() {
    if (++mN > 0) {
      mFactor = RING.add(mFactor, RING.monomial(Z.valueOf(mCoefficient.applyAsInt(mN)), mDegree.applyAsInt(mN)));
      mProduct = RING.multiply(mProduct, mFactor);
    }
    return Collections.max(mProduct);
  }
}
