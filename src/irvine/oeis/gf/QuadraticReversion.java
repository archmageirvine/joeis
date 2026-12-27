package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of A(x) such that A(x*(A(x) - k*A(x)^2)) = x^2.
 * @author Gregory Morse
 */
public class QuadraticReversion extends Sequence1 {

  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private final Series<Z> mInverse = SeriesRing.SZ.reversion(new Series<>() {
    @Override
    public Z coeff(final long n) {
      return mA.get(Math.toIntExact(n));
    }

    @Override
    public long bound() {
      return Long.MAX_VALUE;
    }
  });
  private final int mK;
  private int mN = 0;

  /**
   * Construct the series.
   * @param k coefficient of the quadratic term
   */
  protected QuadraticReversion(final int k) {
    mK = k;
  }

  private Z coefficient(final int n) {
    while (mA.size() <= n) {
      final int j = mA.size();
      Z sum = Z.ZERO;
      for (int i = 1; i < j; ++i) {
        sum = sum.add(mA.get(i).multiply(mA.get(j - i)));
      }
      final Z quadratic = sum.multiply(mK);
      // The inverse B satisfies B(x^2) = x*(A(x) - k*A(x)^2).
      // Its coefficient at (j+1)/2 uses only earlier coefficients of A.
      mA.add((j & 1) == 0 ? quadratic : quadratic.add(mInverse.coeff((j + 1L) / 2)));
    }
    return mA.get(n);
  }

  /**
   * Return a coefficient of the inverse series.
   * @param n index
   * @return coefficient of x^n
   */
  protected Z inverseCoefficient(final int n) {
    coefficient(n);
    return mInverse.coeff(n);
  }

  @Override
  public Z next() {
    return coefficient(++mN);
  }
}
