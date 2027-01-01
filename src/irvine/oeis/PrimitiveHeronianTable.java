package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.LongUtils;
import irvine.math.function.Functions;

/**
 * Primitive Heronian triangles at a specified semiperimeter.
 * @author Gregory Morse
 */
final class PrimitiveHeronianTable {

  private static final long SQUARES_MOD_64 = squareResidues();

  static final class Triangle {
    final long mA;
    final long mB;
    final long mC;
    final long mArea;

    private Triangle(final long a, final long b, final long c, final long area) {
      mA = a;
      mB = b;
      mC = c;
      mArea = area;
    }

    boolean distinct() {
      return mA < mB && mB < mC;
    }

    Triangle scaled(final int factor) {
      return new Triangle(mA * factor, mB * factor, mC * factor, mArea * factor * factor);
    }
  }

  private int[] mKernel = {0, 1};
  private int[] mLargest = {0, 1};
  private final int[] mPrimes = new int[24];
  private final long[] mModulus = new long[mPrimes.length + 1];
  private final long[] mInverse = new long[mPrimes.length];
  private int mDepth;

  private void ensure(final int n) {
    if (n < mKernel.length) {
      return;
    }
    final int required = Math.incrementExact(n);
    final int size = Math.toIntExact(Math.max(required, Math.min(Integer.MAX_VALUE, 2L * mKernel.length)));
    final int[] least = new int[size];
    mKernel = new int[size];
    mLargest = new int[size];
    mKernel[1] = 1;
    mLargest[1] = 1;
    for (int k = 2; k < size; ++k) {
      int p = least[k];
      if (p == 0) {
        p = k;
        for (long j = (long) k * k; j < size; j += k) {
          if (least[(int) j] == 0) {
            least[(int) j] = k;
          }
        }
      }
      final int q = k / p;
      mKernel[k] = q % p == 0 ? mKernel[q / p] : p * mKernel[q];
      mLargest[k] = Math.max(p, mLargest[q]);
    }
  }

  private void moduli(int a, int b) {
    mDepth = 0;
    mModulus[0] = 1;
    while (a > 1 || b > 1) {
      final int p;
      if (mLargest[a] > mLargest[b]) {
        p = mLargest[a];
        a /= p;
      } else {
        p = mLargest[b];
        b /= p;
      }
      final long mod = mModulus[mDepth];
      mPrimes[mDepth] = p;
      mInverse[mDepth] = LongUtils.modInverse(mod % p, p);
      mModulus[++mDepth] = mod * p;
    }
  }

  private static long squareResidues() {
    long mask = 0;
    for (int k = 0; k < 64; ++k) {
      mask |= 1L << (k * k & 63);
    }
    return mask;
  }

  private static void accept(final List<Triangle> triangles, final int s, final int x, final long y, final long z,
                             final long kernel, final long bound) {
    // Both s*x and y*z have the factor kernel. Remove it before the
    // square test, keeping the arithmetic in two products of gap sizes.
    final long square = y * z / kernel;
    if ((SQUARES_MOD_64 & (1L << (square & 63))) == 0) {
      return;
    }
    final long root = Functions.SQRT.l(square);
    if (root * root != square) {
      return;
    }
    final long area = kernel * Functions.SQRT.l((long) s * x / kernel) * root;
    if (area > bound) {
      return;
    }
    final long a = s - Math.max(x, z);
    final long c = s - Math.min(x, y);
    final long b = 2L * s - a - c;
    if (Functions.GCD.l(a, b, c) == 1) {
      triangles.add(new Triangle(a, b, c, area));
    }
  }

  private void sieve(final List<Triangle> triangles, final int s, final int x, final int lo, final int hi,
                     final int level, final long residue) {
    final long mod = mModulus[level];
    final long first = residue >= lo ? residue : residue + ((lo - residue - 1) / mod + 1) * mod;
    if (first > hi) {
      return;
    }
    final int t = s - x;
    if (level == mDepth) {
      for (long y = first; y <= hi; y += mod) {
        accept(triangles, s, x, y, t - y, mod, Long.MAX_VALUE);
      }
    } else {
      final int p = mPrimes[level];
      final long inv = mInverse[level];
      final long r = residue % p;
      // p must divide y or z=t-y. The two lifts are distinct
      // because p cannot divide t in a primitive triangle.
      final long u = residue + mod * ((p - r) * inv % p);
      final long v = residue + mod * (((long) p + t % p - r) * inv % p);
      sieve(triangles, s, x, lo, hi, level + 1, u);
      sieve(triangles, s, x, lo, hi, level + 1, v);
    }
  }

  List<Triangle> at(final int s) {
    if (s < 3) {
      return List.of();
    }
    ensure(s);
    final List<Triangle> triangles = new ArrayList<>();
    final int ks = mKernel[s];
    final int p = mLargest[ks];
    // If p>1, exactly one gap must be divisible by p: none leaves
    // an odd power of p in Heron's product; two force all three.
    // Fix that gap x. If s is a square, fix a smallest gap x instead.
    final int limit = p == 1 ? s / 3 : s - 2;
    for (int x = p; x <= limit; x = Math.addExact(x, p)) {
      final int kx = mKernel[x];
      final int common = (int) Functions.GCD.l(ks, kx);
      final int a = ks / common;
      final int b = kx / common;
      // A prime of the square-free kernel of s*x dividing s-x would
      // divide s and x and would force both other gaps to be divisible.
      if (Functions.GCD.l((long) a * b, s - x) == 1) {
        moduli(a, b);
        sieve(triangles, s, x, p == 1 ? x : 1, (s - x) / 2, 0, 0);
      }
      if (x > limit - p) {
        break;
      }
    }
    return triangles;
  }

  List<Triangle> atArea(final int s, final int bound) {
    // For large s the area bound sharply restricts the two smallest gaps.
    if ((long) s * s <= 16L * bound) {
      return at(s);
    }
    ensure(s);
    final List<Triangle> triangles = new ArrayList<>();
    final long square = (long) s * s;
    final long cap = (long) bound * bound;
    final long rem = cap % square;
    // The sorted largest gap is at least s/3, hence x*y <= 3*A^2/s^2.
    final long pair = 3 * (cap / square)
      + (rem >= (square + 2) / 3 ? 1 : 0) + (rem >= square - square / 3 ? 1 : 0);
    for (int x = 1; (long) x * x <= pair && x <= s / 3; ++x) {
      final int common = (int) Functions.GCD.l(mKernel[s], mKernel[x]);
      final long d = (long) (mKernel[s] / common) * (mKernel[x] / common);
      final long limit = Math.min((s - x) / 2, pair / x);
      // Since y*z = d*r^2, solve the quadratic for y when there
      // are fewer candidate roots r than candidate gaps y.
      final long maxProduct = limit * (s - x - limit);
      if (maxProduct < d) {
        continue;
      }
      if (limit - x > 16 && maxProduct / d < (limit - x) * (limit - x) / 4) {
        final long sum = s - x;
        final long maxSquare = maxProduct / d;
        for (long r = 1; r * r <= maxSquare; ++r) {
          final long disc = sum * sum - 4 * d * r * r;
          if ((SQUARES_MOD_64 & (1L << (disc & 63))) != 0) {
            final long diff = Functions.SQRT.l(disc);
            final long y = (sum - diff) / 2;
            if (diff * diff == disc && y >= x) {
              accept(triangles, s, x, y, sum - y, d, bound);
            }
          }
        }
      } else {
        for (long y = x; y <= limit; ++y) {
          final long z = s - x - y;
          if (y * z % d == 0) {
            accept(triangles, s, x, y, z, d, bound);
          }
        }
      }
    }
    return triangles;
  }
}
