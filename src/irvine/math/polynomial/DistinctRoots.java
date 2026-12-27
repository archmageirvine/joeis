package irvine.math.polynomial;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Count distinct roots of monic integer polynomials.
 * @author Gregory Morse
 */
public final class DistinctRoots {

  private DistinctRoots() { }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  // Monic gcd of f and its derivative modulo a small prime.
  private static long[] gcd(final Polynomial<Z> f, final long p) {
    int m = f.degree();
    int n = m - 1;
    long[] a = new long[m + 1];
    long[] b = new long[m + 1];
    a[0] = f.coeff(0).mod(Z.valueOf(p)).longValueExact();
    for (int i = 1; i <= m; ++i) {
      a[i] = f.coeff(i).mod(Z.valueOf(p)).longValueExact();
      b[i - 1] = a[i] * i % p;
    }
    while (n >= 0) {
      final long inv = Z.valueOf(b[n]).modInverse(Z.valueOf(p)).longValueExact();
      for (int i = m; i >= n; --i) {
        final long mult = a[i] * inv % p;
        for (int j = 0; j <= n; ++j) {
          a[i - j] = (a[i - j] + p - mult * b[n - j] % p) % p;
        }
      }
      final long[] t = a;
      a = b;
      b = t;
      m = n;
      while (n >= 0 && b[n] == 0) {
        --n;
      }
    }
    final long inv = Z.valueOf(a[m]).modInverse(Z.valueOf(p)).longValueExact();
    for (int i = 0; i <= m; ++i) {
      a[i] = (a[i] * inv % p + p) % p;
    }
    return Arrays.copyOf(a, m + 1);
  }

  private static boolean divides(final Z[] g, final Polynomial<Z> f) {
    final Z[] a = f.toArray(new Z[0]);
    final int d = g.length - 1;
    for (int k = f.degree(); k >= d; --k) {
      for (int i = 0; i < d; ++i) {
        a[k - d + i] = a[k - d + i].subtract(a[k].multiply(g[i]));
      }
    }
    for (int i = 0; i < d; ++i) {
      if (!a[i].isZero()) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count distinct complex roots without multiplicity.
   * @param f monic integer polynomial
   * @return number of distinct roots
   */
  public static int count(final Polynomial<Z> f) {
    if (!Z.ONE.equals(f.leadingCoeff())) {
      throw new IllegalArgumentException("Expected a monic polynomial");
    }
    final int n = f.degree();
    Z[] candidate = new Z[n + 1];
    Z modulus = Z.ONE;
    // The true monic gcd survives reduction, so a modular gcd gives an
    // upper bound on its degree. Certify equality by exact division.
    for (long p = Functions.NEXT_PRIME.l(Math.max(n, 1000000)); ; p = Functions.NEXT_PRIME.l(p)) {
      if (p > Integer.MAX_VALUE) {
        throw new ArithmeticException("Modulus too large");
      }
      final long[] g = gcd(f, p);
      if (g.length == 1) {
        return n;
      }
      if (g.length > candidate.length) {
        continue;
      }
      if (g.length < candidate.length) {
        candidate = new Z[g.length];
        Arrays.fill(candidate, Z.ZERO);
        modulus = Z.ONE;
      }
      final long inv = modulus.modInverse(Z.valueOf(p)).longValueExact();
      for (int i = 0; i < g.length; ++i) {
        final long r = ((g[i] - candidate[i].mod(Z.valueOf(p)).longValueExact()) * inv % p + p) % p;
        candidate[i] = candidate[i].add(modulus.multiply(r > p / 2 ? r - p : r));
      }
      modulus = modulus.multiply(p);
      if (divides(candidate, f) && divides(candidate, RING.diff(f))) {
        return n - g.length + 1;
      }
    }
  }
}
