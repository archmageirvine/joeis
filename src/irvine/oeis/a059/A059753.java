package irvine.oeis.a059;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.StringUtils;

/**
 * A059753 Minimal degree of a height one multiple of (x-1)^n.
 * @author Sean A. Irvine
 */
public class A059753 extends Sequence1 {

  // Enumerate multiples of a forced divisor D, from the leading coefficient down.
  // Prune by the least squared norm of a real multiple with those coefficients.
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(IntegerField.SINGLETON);
  private static final long SCALE = 1L << 16;
  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));
  private int mN = 0;
  private int mDegree = 0;
  private Z[] mDivisor;
  private int mOrder;
  private long[][] mWeights;
  private long[] mSum;
  private int[] mCoeffs;

  private Polynomial<Z> divisor() {
    Polynomial<Z> d = RING.pow(Polynomial.create(-1, 1), mN);
    final Fast prime = new Fast();
    for (int p = 2; p <= mN; p = (int) prime.nextPrime(p)) {
      // Modulo x^p-1, (x-1)^p is a multiple of p(x-1). Thus all sums of
      // coefficients in each residue class vanish when this modulus is large enough.
      if (Z.valueOf(p).pow((mN - 1) / (p - 1)).compareTo((mDegree + p) / p) > 0) {
        final long[] cyclotomic = new long[p];
        Arrays.fill(cyclotomic, 1);
        d = RING.multiply(d, Polynomial.create(cyclotomic));
        // At -1 the derivative is then divisible by 2^n. Center the exponents
        // at degree/2 to bound its magnitude by (degree+1)^2/4.
        if (p == 2 && Z.ONE.shiftLeft(mN + 2).compareTo(Z.valueOf(mDegree + 1).square()) > 0) {
          d = RING.multiply(d, Polynomial.create(1, 1));
        }
      }
    }
    // Both components at i are divisible by 2^floor(n/2).
    if (Z.ONE.shiftLeft(mN / 2).compareTo(mDegree / 2 + 1) > 0) {
      d = RING.multiply(d, Polynomial.create(1, 0, 1));
    }
    return d;
  }

  // Given the degree-k multiple f orthogonal to all lower multiples, construct
  // the next one by removing the projection of x*f onto reverse(f). These two
  // polynomials are orthogonal to x times every lower multiple, by reciprocity of D.
  private static Z[] extend(final Z[] f, final Z norm) {
    final int k = f.length - 1;
    Z dot = Z.ZERO;
    for (int i = 0; i < k; ++i) {
      dot = dot.add(f[i].multiply(f[k - 1 - i]));
    }
    final Z[] g = new Z[k + 2];
    Z gcd = Z.ZERO;
    for (int i = 0; i <= k + 1; ++i) {
      g[i] = (i == 0 ? Z.ZERO : f[i - 1].multiply(norm)).subtract(i > k ? Z.ZERO : f[k - i].multiply(dot));
      gcd = gcd.gcd(g[i]);
    }
    for (int i = 0; i < g.length; ++i) {
      g[i] = g[i].divide(gcd);
    }
    return g;
  }

  private void weights() {
    mWeights = new long[mDegree + 1][mDegree + 1];
    Z[] f = mDivisor;
    for (int k = mOrder; k <= mDegree; ++k) {
      Z norm = Z.ZERO;
      for (final Z z : f) {
        norm = norm.add(z.square());
      }
      // Coordinates along f/||f|| of the basis x^j - (x^j mod D). For j < k
      // they vanish. Track the inner product of the remainder with f by recurrence.
      final Z[] r = Arrays.copyOf(f, mDegree + 1);
      for (int j = mOrder; j <= mDegree; ++j) {
        r[j] = Z.ZERO;
        for (int i = 0; i < mOrder; ++i) {
          r[j] = r[j].subtract(mDivisor[i].multiply(r[j - mOrder + i]));
        }
        if (j >= k) {
          final Z v = (j == k ? f[k] : Z.ZERO).subtract(r[j]);
          mWeights[j][k] = v.multiply(SCALE).square().divide(norm).sqrt().longValue() * v.signum();
        }
      }
      if (k < mDegree) {
        f = extend(f, norm);
      }
    }
  }

  private boolean check() {
    // The remaining low coefficients are uniquely determined by divisibility.
    final Z[] a = new Z[mDegree + 1];
    Arrays.fill(a, Z.ZERO);
    for (int j = mDegree; j >= mOrder; --j) {
      final Z c = Z.valueOf(mCoeffs[j]).subtract(a[j]);
      for (int i = 0; i < mOrder; ++i) {
        a[j - mOrder + i] = a[j - mOrder + i].add(c.multiply(mDivisor[i]));
      }
      a[j] = Z.valueOf(mCoeffs[j]);
    }
    for (int i = 0; i < mOrder; ++i) {
      if (a[i].abs().compareTo(Z.ONE) > 0) {
        return false;
      }
    }
    if (a[0].isZero()) {
      return false;
    }
    if (mVerbose) {
      StringUtils.message("Found solution: " + Arrays.toString(a));
    }
    return true;
  }

  private boolean search(final int k, final long bound) {
    if (k < mOrder) {
      return check();
    }
    for (int e = k == mDegree ? 1 : -1; e <= 1; ++e) {
      // Each weight was rounded towards zero with error < 1. Retaining only
      // the low 64 bits cannot increase absolute value, so this is a lower bound.
      final long c = Math.max(0, Math.abs(mSum[k] + e * mWeights[k][k]) - (mDegree - k + 1));
      if (c <= 3037000499L && c * c <= bound) {
        mCoeffs[k] = e;
        for (int i = mOrder; i < k; ++i) {
          mSum[i] += e * mWeights[k][i];
        }
        if (search(k - 1, bound - c * c)) {
          return true;
        }
        for (int i = mOrder; i < k; ++i) {
          mSum[i] -= e * mWeights[k][i];
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    ++mN;
    // The minimum is nondecreasing since each admissible set contains the next.
    while (true) {
      mDivisor = divisor().toArray(new Z[0]);
      mOrder = mDivisor.length - 1;
      if (mOrder <= mDegree) {
        weights();
        mCoeffs = new int[mDegree + 1];
        mSum = new long[mDegree + 1];
        if (search(mDegree, (mDegree + 1L) * SCALE * SCALE)) {
          return Z.valueOf(mDegree);
        }
      }
      ++mDegree;
    }
  }
}
