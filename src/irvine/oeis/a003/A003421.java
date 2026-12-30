package irvine.oeis.a003;

import java.util.Arrays;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.PellIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003421 Nonsquare values of m in the discriminant D = 4*m leading to a new maximum of the L-function of the Dirichlet series L(1) = Sum_{k&gt;0} Kronecker(D,k)/k.
 * @author Gregory Morse
 */
public class A003421 extends Sequence1 {

  private static final int BLOCK = 32768;
  private final double[] mSums = new double[BLOCK];
  private final boolean mMax;
  private int mN = -1;
  private int mBest;
  private double mRecord;

  /**
   * Construct the sequence.
   * @param max select maxima rather than minima
   */
  protected A003421(final boolean max) {
    mMax = max;
  }

  /** Construct the sequence. */
  public A003421() {
    this(true);
  }

  // For D = 4m, a reduced surd (sqrt(m) + b) / a corresponds to
  // m = b^2 + ac, |a-c| < 2b and gcd(a,2b,c) = 1. Each cycle
  // contributes one regulator to the sum of the logarithms.
  private void sieve() {
    Arrays.fill(mSums, 0);
    final long end = (long) mN + BLOCK;
    for (int b = 1; b * (long) b < end; ++b) {
      final long square = (long) b * b;
      for (int a = 1; square + (long) a * a < end; ++a) {
        final int first = Math.max(a, (int) ((mN - square + a - 1) / a));
        final int last = Math.min(a + 2 * b - 1, (int) ((end - 1 - square) / a));
        final int g = Functions.GCD.i(a, 2 * b);
        for (int c = first; c <= last; ++c) {
          if (g == 1 || Functions.GCD.i(g, c) == 1) {
            final long m = square + (long) a * c;
            final double u = Math.sqrt(m) + b;
            mSums[(int) (m - mN)] += a == c ? Math.log(u / a) : Math.log(u * u / (a * (double) c));
          }
        }
      }
    }
  }

  private static CR value(final int n, final int h, final Z x) {
    return CR.valueOf(x.square().subtract(1)).sqrt().add(x).log().multiply(h).divide(CR.valueOf(n).sqrt());
  }

  // cosh(k * acosh(x)) is integral. Use this when the two square
  // roots are commensurable, since the two L-values may then coincide.
  private static Z cosh(final Z x, final long k) {
    Z a = Z.ONE;
    Z b = x;
    for (long j = 1; j < k; ++j) {
      final Z c = x.multiply(b).multiply2().subtract(a);
      a = b;
      b = c;
    }
    return b;
  }

  private boolean isRecord(final double t) {
    if (Math.abs(t - mRecord) > Math.max(t, 1) * 1e-8) {
      return mMax ? t > mRecord : t < mRecord;
    }
    // Close comparisons: twice L(1) equals h+(4n) * acosh(x) / sqrt(n).
    final int h = RealQuadraticClassNumber.count(Math.multiplyExact(4, mN), true);
    final int bestH = RealQuadraticClassNumber.count(Math.multiplyExact(4, mBest), true);
    final Z x = new PellIterator(Z.valueOf(mN)).next()[0];
    final Z bestX = new PellIterator(Z.valueOf(mBest)).next()[0];
    final int g = Functions.GCD.i(mN, mBest);
    final int a = Functions.SQRT.i(mN / g);
    final int b = Functions.SQRT.i(mBest / g);
    if (a * a == mN / g && b * b == mBest / g) {
      final int cmp = cosh(x, (long) b * h).compareTo(cosh(bestX, (long) a * bestH));
      return mMax ? cmp > 0 : cmp < 0;
    }
    final int cmp = value(mN, h, x).compareTo(value(mBest, bestH, bestX));
    return mMax ? cmp > 0 : cmp < 0;
  }

  /**
   * Resume the search after a previously computed record.
   * @param n record argument
   * @return the record argument
   */
  protected Z resumeAfter(final int n) {
    mN = n;
    mBest = n;
    mRecord = 0;
    return Z.valueOf(n);
  }

  @Override
  public Z next() {
    if (mBest != 0 && mRecord == 0) {
      mN = mBest - mBest % BLOCK;
      sieve();
      mN = mBest;
      mRecord = mSums[mBest % BLOCK] / Math.sqrt(mBest);
    }
    if (!mMax && mN < 0) {
      // The principal character at m = 1 gives a divergent series.
      mRecord = Double.POSITIVE_INFINITY;
      mN = 0;
      sieve();
      return Z.ONE;
    }
    while (true) {
      final int k = ++mN % BLOCK;
      if (k == 0) {
        sieve();
      }
      if (mN >= 2 && !Z.valueOf(mN).isSquare()) {
        final double t = mSums[k] / Math.sqrt(mN);
        if (isRecord(t)) {
          mBest = mN;
          mRecord = t;
          return Z.valueOf(mN);
        }
      }
    }
  }
}
