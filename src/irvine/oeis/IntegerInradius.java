package irvine.oeis;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Statistics of integer triangles of prescribed integer inradius.
 * @author Gregory Morse
 */
public abstract class IntegerInradius extends Sequence1 {

  /** Statistics of one radius. */
  private static final class Counts {
    private long mCount;
    private long mPrimitive;
    private long mCoprime;
    private long mMiddle = Long.MAX_VALUE;
    private long mLongest = Long.MAX_VALUE;
    private long mSemiperimeter = Long.MAX_VALUE;

    private void add(final long n, final long x, final long y, final long z) {
      final long a = x + y;
      final long b = x + z;
      final long c = y + z;
      ++mCount;
      final long g = Functions.GCD.l(Functions.GCD.l(a, b), c);
      if (g == 1) {
        ++mCoprime;
      }
      if (Functions.GCD.l(g, n) == 1) {
        ++mPrimitive;
      }
      mMiddle = Math.min(mMiddle, b);
      mLongest = Math.min(mLongest, c);
      mSemiperimeter = Math.min(mSemiperimeter, a + z);
    }
  }

  /** Statistic of interest. */
  protected enum Statistic {
    /** All triangles. */
    COUNT,
    /** No common factor of sides and inradius. */
    PRIMITIVE,
    /** Coprime sides. */
    COPRIME,
    /** Minimum middle side. */
    MIDDLE,
    /** Minimum longest side. */
    LONGEST,
    /** Minimum perimeter. */
    PERIMETER,
    /** Minimum area. */
    AREA
  }

  private static final Fast PRIME = new Fast();
  private static int[] sRoots = new int[16];
  private static long sRadius;
  private static Counts sCounts;

  private static int root(final int p) {
    if (p >= sRoots.length) {
      sRoots = Arrays.copyOf(sRoots, 2 * p);
    }
    if (sRoots[p] == 0) {
      sRoots[p] = Z.valueOf(p - 1).modSqrt(Z.valueOf(p)).intValueExact();
    }
    return sRoots[p];
  }

  // Sieve the factors of x^2 + n^2. The only possible odd prime factors
  // not dividing n are 1 mod 4, with x congruent to either square root
  // of -1 times n. Store small prime factors once, ignoring multiplicity.
  private static int[][] sieve(final int n, final int limit) {
    final int[][] factors = new int[limit + 1][];
    for (int p = 2; p <= 2 * n; p = (int) PRIME.nextPrime(p)) {
      if (n % p == 0) {
        mark(factors, p, p);
      } else if (p == 2) {
        mark(factors, 1, p);
      } else if ((p & 3) == 1) {
        final int r = (int) ((long) root(p) * n % p);
        mark(factors, r, p);
        mark(factors, p - r, p);
      }
    }
    return factors;
  }

  private static void mark(final int[][] factors, final int start, final int p) {
    for (int x = start; x < factors.length; x += p) {
      if (factors[x] == null) {
        factors[x] = new int[16];
      }
      final int[] row = factors[x];
      row[++row[0]] = p;
    }
  }

  private static final class Divisors {
    private long[] mValues = new long[64];
    private int mSize;

    private void append(final long p, final int start) {
      final int end = mSize;
      if (2 * end > mValues.length) {
        mValues = Arrays.copyOf(mValues, 2 * end);
      }
      for (int k = start; k < end; ++k) {
        mValues[mSize++] = mValues[k] * p;
      }
    }

    private void set(long m, final int[] factors) {
      mSize = 1;
      mValues[0] = 1;
      if (factors != null) {
        for (int j = 1; j <= factors[0]; ++j) {
          final int p = factors[j];
          int start = 0;
          do {
            final int end = mSize;
            append(p, start);
            start = end;
            m /= p;
          } while (m % p == 0);
        }
      }
      if (m > 1) {
        append(m, 0);
      }
    }
  }

  private static Counts compute(final int n) {
    // Let x <= y <= z be the semiperimeter minus each side. The
    // perimeter is even by Heron's formula. With h = n^2 we have
    // xyz = h(x+y+z), so x^2 <= xy <= 3h and
    // (xy-h)(xz-h) = h(x^2+h). Write xy-h = uv, u = gcd(xy-h,h).
    final long h = (long) n * n;
    final int limit = Functions.SQRT.i(Math.multiplyExact(3, h));
    final int[][] factors = sieve(n, limit);
    final long[] divisors = Arrays.stream(Jaguar.factor(h).divisorsSorted()).mapToLong(Z::longValueExact).toArray();
    final Divisors div = new Divisors();
    final Counts counts = new Counts();
    for (int x = 1; x <= limit; ++x) {
      final long m = h + (long) x * x;
      div.set(m, factors[x]);
      for (int j = 0; j < div.mSize; ++j) {
        final long v = div.mValues[j];
        final long bound = 2 * h / v;
        for (final long u : divisors) {
          if (u > bound) {
            break;
          }
          final long xy = u * v + h;
          if (xy % x == 0 && xy >= m - h && Functions.GCD.l(v, h / u) == 1) {
            final long xz = Math.addExact(h, Math.multiplyExact(h / u, m / v));
            if (xz >= xy && xz % x == 0) {
              counts.add(n, x, xy / x, xz / x);
            }
          }
        }
      }
    }
    return counts;
  }

  private static synchronized Counts counts(final int n) {
    if (sRadius != n) {
      sCounts = compute(n);
      sRadius = n;
    }
    return sCounts;
  }

  private final Statistic mStatistic;
  private int mN = 0;

  protected IntegerInradius(final Statistic statistic) {
    mStatistic = statistic;
  }

  @Override
  public Z next() {
    final Counts c = counts(++mN);
    switch (mStatistic) {
      case COUNT:
        return Z.valueOf(c.mCount);
      case PRIMITIVE:
        return Z.valueOf(c.mPrimitive);
      case COPRIME:
        return Z.valueOf(c.mCoprime);
      case MIDDLE:
        return Z.valueOf(c.mMiddle);
      case LONGEST:
        return Z.valueOf(c.mLongest);
      case PERIMETER:
        return Z.valueOf(c.mSemiperimeter).multiply2();
      case AREA:
        return Z.valueOf(c.mSemiperimeter).multiply(mN);
      default:
        throw new UnsupportedOperationException();
    }
  }
}
