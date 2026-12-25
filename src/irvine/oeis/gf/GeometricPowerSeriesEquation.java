package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Solve an equality of two sums of the form
 * {@code Sum_{m>=0} x^m*A^(p*m)/(1-x*A^(r*m+t))}, with A(0)=1.
 * The initial coefficient selects the branch when the first derivative cancels.
 * @author Gregory Morse
 */
public abstract class GeometricPowerSeriesEquation extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final Z mLinear;
  private final int[] mLeft;
  private final int[] mRight;
  private final Map<Long, Z> mPowers = new HashMap<>();

  /**
   * Construct the series equation.
   * @param linear coefficient of x
   * @param left parameters p, r, and t on the left
   * @param right parameters p, r, and t on the right
   */
  protected GeometricPowerSeriesEquation(final long linear, final int[] left, final int[] right) {
    mLinear = Z.valueOf(linear);
    mLeft = left.clone();
    mRight = right.clone();
  }

  private Z power(final int exponent, final int degree) {
    if (degree == 0) {
      return Z.ONE;
    }
    if (exponent == 0) {
      return Z.ZERO;
    }
    final long key = ((long) exponent << 32) | degree;
    final Z cached = mPowers.get(key);
    if (cached != null) {
      return cached;
    }
    // Compare coefficients in A*(A^e)' = e*A'*A^e.
    Z total = Z.ZERO;
    for (int j = 1; j <= degree && j < mA.size(); ++j) {
      total = total.add(mA.get(j).multiply(power(exponent, degree - j)).multiply((exponent + 1L) * j - degree));
    }
    final Z result = total.divide(degree);
    mPowers.put(key, result);
    return result;
  }

  private Z sum(final int[] parameters, final int degree, final int derivativeAt) {
    Z total = Z.ZERO;
    for (int m = 0; m <= degree; ++m) {
      for (int d = 0; d <= degree - m; ++d) {
        final int exponent = parameters[0] * m + d * (parameters[1] * m + parameters[2]);
        final int k = degree - m - d;
        if (derivativeAt == 0) {
          total = total.add(power(exponent, k));
        } else if (exponent != 0 && k >= derivativeAt) {
          total = total.add(power(exponent - 1, k - derivativeAt).multiply(exponent));
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n < 2) {
      final Z initial = n == 0 ? Z.ONE : mLinear;
      mA.add(initial);
      return initial;
    }
    mPowers.clear();
    // Both sides have constant summand 1, so a(n) first occurs at x^(n+1).
    // At degrees n+1 and n+2 no square of the new term can occur for n>=2.
    int degree = n + 1;
    Z slope = sum(mLeft, degree, n).subtract(sum(mRight, degree, n));
    if (slope.isZero()) {
      ++degree;
      slope = sum(mLeft, degree, n).subtract(sum(mRight, degree, n));
    }
    final Z[] division = sum(mRight, degree, 0).subtract(sum(mLeft, degree, 0)).divideAndRemainder(slope);
    if (!division[1].isZero()) {
      throw new ArithmeticException("The series coefficient is not integral.");
    }
    mA.add(division[0]);
    return division[0];
  }
}
