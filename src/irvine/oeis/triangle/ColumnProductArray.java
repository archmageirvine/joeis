package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * An array with column k giving coefficients of a product of dilated polynomials.
 * @author Gregory Morse
 */
public class ColumnProductArray extends UpperLeftTriangle {

  /** Weights of the positive-degree terms of the column polynomial. */
  protected enum Weight {
    /** Coefficient j. */
    LINEAR,
    /** Coefficient j!. */
    FACTORIAL,
    /** Coefficient 1/j!. */
    INVERSE_FACTORIAL
  }

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final MemoryFunction1<MemorySequence> mColumns;

  /**
   * Construct the array with column k given by the unit polynomial of degree k.
   * @param offset sequence offset
   * @param weight positive-degree coefficient weights
   * @param alternating negate the odd coefficients of the polynomial
   * @param power power to which to raise each factor
   * @param odd restrict dilations to odd indices
   * @param exponential use factorial-scaled output coefficients
   */
  protected ColumnProductArray(final int offset, final Weight weight, final boolean alternating, final int power,
                              final boolean odd, final boolean exponential) {
    super(offset, 0, 0, -1);
    mColumns = new MemoryFunction1<>() {
      @Override
      protected MemorySequence compute(final int k) {
        final List<Q> coeffs = new ArrayList<>();
        coeffs.add(Q.ONE);
        for (int j = 1; j <= k; ++j) {
          final Q c;
          switch (weight) {
            case FACTORIAL:
              c = new Q(Functions.FACTORIAL.z(j));
              break;
            case INVERSE_FACTORIAL:
              c = new Q(Z.ONE, Functions.FACTORIAL.z(j));
              break;
            default:
              c = new Q(j);
              break;
          }
          coeffs.add(alternating && (j & 1) != 0 ? c.negate() : c);
        }
        final Series<Q> f = Series.create(coeffs);
        final Series<Q> derivative = SQ.divide(SQ.diff(f), f);
        final LambdaSequence weights = new LambdaSequence(1, n -> {
          // For a factor P(x^d), [x^n] x*P(x^d)'/P(x^d)
          // is zero unless d divides n, when it is d*[x^(n/d-1)] P'/P.
          Q sum = Q.ZERO;
          for (long d = 1; d <= n / d; ++d) {
            if (n % d == 0) {
              final long e = n / d;
              if (!odd || (d & 1) == 1) {
                sum = sum.add(derivative.coeff(e - 1).multiply(d));
              }
              if (d != e && (!odd || (e & 1) == 1)) {
                sum = sum.add(derivative.coeff(d - 1).multiply(e));
              }
            }
          }
          final Q scaled = exponential ? sum.multiply(power).multiply(Functions.FACTORIAL.z(n - 1)) : sum.multiply(power);
          if (!scaled.isInteger()) {
            throw new ArithmeticException("Nonintegral column logarithmic derivative coefficient");
          }
          return scaled.num();
        });
        return exponential ? new EgfExponentialTransform(weights) : new LogDerivativeTransform(weights);
      }
    };
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.get(k).a(n);
  }
}
