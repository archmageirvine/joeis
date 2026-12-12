package irvine.oeis.a185;

import java.util.Arrays;

import irvine.math.MemoryFunction1;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A185646 Square array A(n,m), n&gt;=0, m&gt;=0, read by antidiagonals, where column m is the expansion of g.f. 1/ (1-x^1*(1-x^(m+1))/ (1-x^2*(1-x^(m+2))/ (1- ... ))).
 * @author Gregory Morse
 */
public class A185646 extends UpperLeftTriangle {

  private static final class Column {
    private final int mIndex;
    private int mDepth = -1;
    private long mPrecision = 0;
    private Series<Z> mSeries;

    private Column(final int index) {
      mIndex = index;
    }

    private Z coeff(final int n) {
      if (n >= mPrecision) {
        // Omitting level d+1 changes the coefficient series first at
        // degree at least 1+2+...+(d+1).
        while (n >= mPrecision) {
          mPrecision += ++mDepth + 1;
        }
        final int length = Math.toIntExact(mPrecision);
        Z[] numerator = new Z[length];
        Arrays.fill(numerator, Z.ZERO);
        numerator[0] = Z.ONE;
        Z[] denominator = numerator;
        for (int d = mDepth; d > 0; --d) {
          final Z[] next = denominator.clone();
          for (int j = d; j < length; ++j) {
            next[j] = next[j].subtract(numerator[j - d]);
          }
          final long correction = 2L * d + mIndex;
          for (long j = correction; j < length; ++j) {
            next[(int) j] = next[(int) j].add(numerator[(int) (j - correction)]);
          }
          numerator = denominator;
          denominator = next;
        }
        mSeries = SeriesRing.SZ.divide(Series.create(numerator), Series.create(denominator));
      }
      return mSeries.coeff(n);
    }
  }

  private final MemoryFunction1<Column> mColumns = new MemoryFunction1<>() {
    @Override
    protected Column compute(final int k) {
      return new Column(k);
    }
  };

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.get(k).coeff(n);
  }
}
