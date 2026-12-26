package irvine.oeis.a379;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.BilateralReversionSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A379200 G.f. A(x,y) satisfies 1/x = Sum_{n=-oo..+oo} A(x,y)^n * (A(x,y)^n + y)^(n+1), as a triangle of coefficients T(n,k) of x^n*y^k in A(x,y), read by rows.
 * @author Gregory Morse
 */
public class A379200 extends Triangle {

  private final List<Series<Z>> mEvaluations = new ArrayList<>();
  private Z[] mCoefficients;

  /** Construct the sequence. */
  public A379200() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      mEvaluations.add(BilateralReversionSequence.reversion(1, 1, 0, Z.valueOf(n), 1, 1));
      final Z[] differences = new Z[n + 1];
      for (int j = 0; j <= n; ++j) {
        differences[j] = mEvaluations.get(j).coeff(n + 1L);
      }
      // Interpolate in y on 0,...,n; the coefficient of x^(n+1) has degree at most n.
      final Z denominator = Functions.FACTORIAL.z(n);
      mCoefficients = new Z[n + 1];
      Arrays.fill(mCoefficients, Z.ZERO);
      final Z[] basis = new Z[n + 1];
      basis[0] = Z.ONE;
      for (int j = 0; j <= n; ++j) {
        final Z scale = differences[0].multiply(denominator.divide(Functions.FACTORIAL.z(j)));
        for (int i = 0; i <= j; ++i) {
          mCoefficients[i] = mCoefficients[i].add(scale.multiply(basis[i]));
        }
        if (j < n) {
          basis[j + 1] = basis[j];
          for (int i = j; i > 0; --i) {
            basis[i] = basis[i - 1].subtract(basis[i].multiply(j));
          }
          basis[0] = basis[0].multiply(-j);
          for (int i = 0; i < n - j; ++i) {
            differences[i] = differences[i + 1].subtract(differences[i]);
          }
        }
      }
      for (int j = 0; j <= n; ++j) {
        mCoefficients[j] = mCoefficients[j].divide(denominator);
      }
    }
    return mCoefficients[k];
  }
}
