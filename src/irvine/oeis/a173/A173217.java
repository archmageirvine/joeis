package irvine.oeis.a173;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.GeometricPolynomialSum;

/**
 * A173217 G.f.: A(x) = Sum_{n&gt;=0} (1 + x)^(n^2) / 2^(n+1).
 * @author Gregory Morse
 */
public class A173217 extends Sequence0 {

  private final LongUnaryOperator mExponent;
  private final int mScale;
  private final List<Z> mValues = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the series with a quadratic exponent.
   * @param exponent exponent of the binomial
   * @param scale overall multiplier
   */
  protected A173217(final LongUnaryOperator exponent, final int scale) {
    mExponent = exponent;
    mScale = scale;
  }

  /** Construct the sequence. */
  public A173217() {
    this(j -> j * j, 1);
  }

  @Override
  public Z next() {
    ++mN;
    // Advance the existing binomials by one column; only two new samples are needed.
    for (int j = 0; j < mValues.size(); ++j) {
      mValues.set(j, mValues.get(j).multiply(mExponent.applyAsLong(j) - mN + 1).divide(mN));
    }
    while (mValues.size() <= 2 * mN) {
      mValues.add(Binomial.binomial(mExponent.applyAsLong(mValues.size()), mN));
    }
    return GeometricPolynomialSum.sum(2L * mN, j -> mValues.get((int) j)).multiply(mScale);
  }
}
