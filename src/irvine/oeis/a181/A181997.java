package irvine.oeis.a181;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A181997 G.f. satisfies: x = Sum_{n&gt;=1} 1/A(x)^(3*n) * Product_{k=1..n} (1 - 1/A(x)^k).
 * @author Gregory Morse
 */
public class A181997 extends Sequence0 {

  private final Series<Z> mInverse;
  private long mN = -1;

  // With A = 1+t, let F(d) denote the sum with exterior exponent d*n.
  // Removing the final factor of the product gives
  // F(d) = t + (A - A^(d-h+1)) F(d-h), where h is the step in the product.
  private static final class Sum implements Series<Z> {
    private final int mD;
    private final int mH;
    private final long mBound;
    private final List<Series<Z>> mFactors = new ArrayList<>();
    private final List<List<Z>> mSums = new ArrayList<>();
    private int mDegree;

    private Sum(final int d, final int h) {
      mD = d;
      mH = h;
      // At d=h the sum is just t, so the recurrence terminates for positive multiples of h.
      final long k = d / h;
      mBound = d > 0 && d % h == 0 ? k + h * k * (k - 1) / 2 : Long.MAX_VALUE;
    }

    @Override
    public long bound() {
      return mBound;
    }

    @Override
    public Z coeff(final long n) {
      if (n == 0 || n > mBound) {
        return Z.ZERO;
      }
      while (mDegree < n) {
        ++mDegree;
        final int count = mBound == Long.MAX_VALUE ? mDegree : Math.min(mDegree, mD / mH);
        if (mSums.size() < count) {
          mSums.add(new ArrayList<>(List.of(Z.ZERO)));
          mFactors.add(SeriesRing.SZ.pow(Series.create(1, 1), mD - (long) count * mH + 1));
        }
        // Compute one diagonal, deepest sum first.
        for (int i = count - 1; i >= 0; --i) {
          final int k = mDegree - i;
          Z sum = k == 1 ? Z.ONE : Z.ZERO;
          if (i + 1 < count) {
            final List<Z> lower = mSums.get(i + 1);
            sum = lower.get(k - 1);
            for (int j = 1; j < k; ++j) {
              sum = sum.subtract(mFactors.get(i).coeff(j).multiply(lower.get(k - j)));
            }
          }
          mSums.get(i).add(sum);
        }
      }
      return mSums.get(0).get((int) n);
    }
  }

  protected A181997(final int d, final int h) {
    mInverse = SeriesRing.SZ.reversion(new Sum(d, h));
  }

  /** Construct the sequence. */
  public A181997() {
    this(3, 1);
  }

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mInverse.coeff(mN);
  }
}
