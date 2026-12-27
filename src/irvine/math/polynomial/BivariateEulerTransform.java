package irvine.math.polynomial;

import irvine.math.api.Field;
import irvine.math.group.PolynomialRing;

/**
 * Incremental Euler transform for objects counted by size and a second additive statistic.
 * @param <E> coefficient type
 * @author Gregory Morse
 */
public class BivariateEulerTransform<E> {

  private final Field<E> mField;
  private final PolynomialRing<E> mRing;
  private final Polynomial<Polynomial<E>> mInput;
  private final Polynomial<Polynomial<E>> mDerivative;
  private final Polynomial<Polynomial<E>> mOutput;

  /**
   * Construct an Euler transform.
   * @param field field of the coefficients
   */
  public BivariateEulerTransform(final Field<E> field) {
    mField = field;
    mRing = new PolynomialRing<>(field);
    final PolynomialRing<Polynomial<E>> outer = new PolynomialRing<>(mRing);
    mInput = outer.empty();
    mDerivative = outer.empty();
    mOutput = outer.empty();
    mInput.add(mRing.zero());
    mDerivative.add(mRing.zero());
    mOutput.add(mRing.one());
  }

  /**
   * Add the next row of object counts, starting with size one.
   * @param row counts by the second statistic
   * @return counts of multisets of the same total size
   */
  public Polynomial<E> next(final Polynomial<E> row) {
    final int n = mInput.size();
    mInput.add(row);
    // For the multiset series B, compute [x^n] x B'/B.
    Polynomial<E> d = mRing.zero();
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        d = mRing.add(d, mRing.multiply(mInput.get(k).substitutePower(n / k), mField.coerce(k)));
      }
    }
    mDerivative.add(d);
    Polynomial<E> sum = d;
    for (int k = 1; k < n; ++k) {
      sum = mRing.add(sum, mRing.multiply(mDerivative.get(k), mOutput.get(n - k)));
    }
    final Polynomial<E> result = mRing.empty();
    for (final E c : sum) {
      result.add(mField.divide(c, mField.coerce(n)));
    }
    mOutput.add(result);
    return result;
  }
}
