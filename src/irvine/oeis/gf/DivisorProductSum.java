package irvine.oeis.gf;

import java.util.Arrays;
import java.util.function.IntBinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Sums of products indexed by the divisors of each positive integer.
 * @author Gregory Morse
 */
public class DivisorProductSum extends AbstractSequence {

  /** How the products enter the generating function. */
  public enum Form {
    /** Sum x^k P_k(x). */
    ORDINARY,
    /** Logarithmic generating function sum x^k P_k(x)/k. */
    LOGARITHMIC,
    /** Exponential of the logarithmic sum, using the result in each factor. */
    IMPLICIT
  }

  /** All factors of the k-th product use x^k. */
  protected static final IntBinaryOperator COMMON_DEGREE = (k, d) -> k;

  private final Form mForm;
  private final boolean mReciprocal;
  private final IntBinaryOperator mScale;
  private final IntBinaryOperator mDegree;
  private final IntBinaryOperator mPower;
  private final LogDerivativeTransform mSeries;
  private int mN;

  /**
   * Construct the sum with factors F(c x^j)^r.
   * @param form generating function convention
   * @param reciprocal use F(t) = 1/(1-t) instead of 1+t (implicit sums use the series itself)
   * @param scale c as a function of k and its divisor d
   * @param degree j as a function of k and d
   * @param power r as a function of k and d
   */
  protected DivisorProductSum(final Form form, final boolean reciprocal, final IntBinaryOperator scale,
                              final IntBinaryOperator degree, final IntBinaryOperator power) {
    super(form == Form.LOGARITHMIC ? 1 : 0);
    mForm = form;
    mReciprocal = reciprocal;
    mScale = scale;
    mDegree = degree;
    mPower = power;
    mN = form == Form.ORDINARY ? -1 : 0;
    mSeries = new LogDerivativeTransform(new Sequence1() {
      @Override
      public Z next() {
        return coefficient(++mN);
      }
    });
  }

  private void multiply(final Z[] a, final int j, final int c) {
    if (mForm == Form.IMPLICIT) {
      for (int i = a.length - 1; i >= j; --i) {
        Z factor = Z.ONE;
        for (int t = 1; t <= i / j; ++t) {
          factor = factor.multiply(c);
          a[i] = a[i].add(a[i - t * j].multiply(factor).multiply(mSeries.a(t)));
        }
      }
    } else if (mReciprocal) {
      for (int i = j; i < a.length; ++i) {
        a[i] = a[i].add(a[i - j].multiply(c));
      }
    } else {
      for (int i = a.length - 1; i >= j; --i) {
        a[i] = a[i].add(a[i - j].multiply(c));
      }
    }
  }

  private Z coefficient(final int n) {
    Z sum = Z.ONE; // The product at k = n contributes only its constant term.
    for (int k = 1; k < n; ++k) {
      // In the common-degree case use x^k as the variable.
      final int unit = mDegree == COMMON_DEGREE ? k : 1;
      if (n % unit != 0) {
        continue;
      }
      final int target = (n - k) / unit;
      final Z[] a = new Z[target + 1];
      Arrays.fill(a, Z.ZERO);
      a[0] = Z.ONE;
      for (final Z div : Jaguar.factor(k).divisors()) {
        final int d = div.intValue();
        final int step = mDegree.applyAsInt(k, d) / unit;
        final int scale = mScale.applyAsInt(k, d);
        final int power = mPower.applyAsInt(k, d);
        for (int r = 0; r < power; ++r) {
          multiply(a, step, scale);
        }
      }
      if (!a[target].isZero()) {
        if (mForm == Form.ORDINARY) {
          sum = sum.add(a[target]);
        } else {
          final Z[] qr = a[target].multiply(n).divideAndRemainder(Z.valueOf(k));
          if (!qr[1].isZero()) {
            throw new ArithmeticException("Nonintegral logarithmic contribution");
          }
          sum = sum.add(qr[0]);
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return mForm == Form.IMPLICIT ? mSeries.next() : coefficient(++mN);
  }
}
