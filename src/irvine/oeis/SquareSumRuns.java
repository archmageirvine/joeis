package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Runs of consecutive squares (optionally of odd integers) with square sum.
 * @author Gregory Morse
 */
public class SquareSumRuns extends Sequence1 {

  private final boolean mOdd;
  private final int mColumn;
  private int mN = 0;
  private int mSqrt;
  private Z mBest;
  private Z[] mPrimes;
  private FactorSequence mFactors;
  private long[] mTerms = new long[64];

  /**
   * Construct a sequence of runs.
   * @param odd restrict to consecutive odd integers
   * @param column 0 for length, 1 for least start, 2 for square root
   */
  public SquareSumRuns(final boolean odd, final int column) {
    mOdd = odd;
    mColumn = column;
  }

  private void update(final Z y) {
    if (mBest == null || y.compareTo(mBest) < 0) {
      mBest = y;
    }
  }

  // With g = gcd(x,y), M = (x^2 - n*y^2)/g^2 and r = -x/y (after
  // cancellation) modulo M, (x + r*y)/(M*y) approximates (sqrt(n)+r)/M
  // within 1/(2*(y/g)^2). Thus its reduced denominator y/g occurs among
  // the convergents. The signed next complete denominator gives the norm.
  private void search(final long g, final long m, final long r) {
    long p = r;
    long q = m;
    long prev = 1;
    long den = 0;
    long oldQ = r <= LongUtils.MODLIMIT ? (mN - r * r) / m : Z.valueOf(mN).subtract(Z.valueOf(r).square()).divide(m).longValueExact();
    long marker = 0;
    int pos = 0;
    final long cap = mN + 2L;
    while (true) {
      // Once reduced and above the minimum start, only parity matters.
      if (den >= cap && p > 0 && p <= mSqrt && q > mSqrt - p && q <= mSqrt + p) {
        final long state = (((p << 18) + q) << 3) + ((pos & 1) << 2) + ((prev & 1) << 1) + (den & 1);
        if (state == marker) {
          return;
        }
        if (marker == 0) {
          marker = state;
        }
      }
      final long a = Math.floorDiv(p + mSqrt + (q < 0 ? 1 : 0), q);
      if (pos == mTerms.length) {
        mTerms = java.util.Arrays.copyOf(mTerms, 2 * pos);
      }
      mTerms[pos++] = a;
      final long nextP = a * q - p;
      final long nextQ = oldQ + a * (p - nextP);
      oldQ = q;
      q = nextQ;
      p = nextP;
      final long d = a * den + prev;
      prev = den;
      den = d >= cap || d < 0 ? cap + ((d ^ cap) & 1) : d;
      if (q == ((pos & 1) == 0 ? 1 : -1) && g * den >= mN && ((g * den - mN) & 1) == (mOdd ? 0 : 1)) {
        Z u = Z.ONE;
        Z v = Z.ZERO;
        for (int k = 0; k < pos; ++k) {
          final Z t = v.multiply(mTerms[k]).add(u);
          u = v;
          v = t;
        }
        update(v.multiply(g));
        return;
      }
    }
  }

  // Lift a root modulo h to the remaining powers of the same prime.
  private void lift(final int i, final long g, final long m, final long r, final long h, final long s, final int e) {
    final long p = mPrimes[i].longValueExact();
    if (e == 0) {
      final long t = Math.floorMod((s - r % h) * LongUtils.modInverse(m % h, h), h);
      roots(i + 1, g, m * h, r + m * t);
    } else {
      final long diff = Math.floorMod((mN - s * s) / h, p);
      if (2 * s % p == 0) {
        if (diff == 0) {
          for (long t = 0; t < p; ++t) {
            lift(i, g, m, r, h * p, s + h * t, e - 1);
          }
        }
      } else {
        final long t = diff * LongUtils.modInverse(2 * s % p, p) % p;
        lift(i, g, m, r, h * p, s + h * t, e - 1);
      }
    }
  }

  private void roots(final int i, final long g, final long m, final long r) {
    if (i == mPrimes.length) {
      search(g, m, r);
      return;
    }
    final Z prime = mPrimes[i];
    final long p = prime.longValueExact();
    final long s = mN % p < 2 ? mN % p : p % 4 == 1 ? prime.subtract(1).modSqrt(prime).longValueExact() : -1;
    long scale = g;
    for (int e = mFactors.getExponent(prime); e >= 0; e -= 2) {
      if (e == 0) {
        roots(i + 1, scale, m, r);
      } else if (s >= 0) {
        lift(i, scale, m, r, p, s, e - 1);
        if (s != 0 && p != 2) {
          lift(i, scale, m, r, p, p - s, e - 1);
        }
      }
      scale *= p;
    }
  }

  private boolean possible(final long norm, final int mod) {
    for (int y = (mN + (mOdd ? 0 : 1)) & 1; y < 2 * mod; y += 2) {
      final long v = (norm + (long) mN * y * y) % mod;
      for (int x = 0; x < mod; x += mOdd ? 1 : 2) {
        if (x * x % mod == v) {
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    while (true) {
      // x^2 - n*y^2 = n(n^2-1)/3, with y = 2*start+n-1 for ordinary
      // runs and y = start+n-1 for odd runs. The latter use x, not x/2.
      final long norm = Math.multiplyExact((long) mN * mN - 1, mN) / 3;
      if (possible(norm, 16) && possible(norm, 9)) {
        mBest = null;
        mSqrt = Functions.SQRT.i(mN);
        final FactorSequence fs = Jaguar.factor(norm);
        if (mSqrt * mSqrt == mN) {
          for (final Z d : fs.divisors()) {
            final long lo = d.longValueExact();
            final long diff = norm / lo - lo;
            final long y = diff / (2 * mSqrt);
            if (diff % (2 * mSqrt) == 0 && y >= mN && ((y - mN) & 1) == (mOdd ? 0 : 1)) {
              update(Z.valueOf(y));
            }
          }
        } else {
          mPrimes = fs.toZArray();
          mFactors = fs;
          roots(0, 1, 1, 0);
        }
        if (mBest != null) {
          if (mColumn == 0) {
            return Z.valueOf(mN);
          }
          final Z v = mColumn == 1 ? mBest.subtract(mN - 1) : mBest.square().multiply(mN).add(norm).sqrt();
          return mOdd ? v : v.divide2();
        }
      }
      ++mN;
    }
  }
}
