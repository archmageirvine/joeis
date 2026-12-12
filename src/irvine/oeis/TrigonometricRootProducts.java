package irvine.oeis;

import java.util.Arrays;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;

/**
 * Products over sine- and cosine-squared values using exact resultants.
 * @author Gregory Morse
 */
public final class TrigonometricRootProducts {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private static final PolynomialRingField<Q> RAT = new PolynomialRingField<>(Rationals.SINGLETON);
  private static final Polynomial<Z> X2 = Polynomial.create(-2, 1);

  /** Multisets of roots, scaled by four. */
  public enum Spectrum {
    /** sin^2(j pi/(2n+1)), 1 through n. */
    ODD_SIN,
    /** cos^2(j pi/(2n+1)), 1 through n. */
    ODD_COS,
    /** sin^2(j pi/(2n)), 1 through n-1. */
    HALF_SIN,
    /** sin^2(j pi/n), 1 through n-1. */
    CIRCLE_SIN,
    /** cos^2(j pi/n), 1 through n-1. */
    CIRCLE_COS,
    /** sin^2((2j-1) pi/(2n)), 1 through n. */
    TWISTED_SIN,
    /** sin^2((2j-1) pi/n), 1 through n. */
    ODD_MULTIPLES,
    /** sin^2(2j pi/n), 1 through n-1. */
    DOUBLE_CIRCLE,
    /** sin^2(j pi/n), 1 through floor((n-1)/2). */
    DISTINCT_SIN,
    /** sin^2((2j-1) pi/(4n)), 1 through n. */
    HALF_TWISTED
  }

  private TrigonometricRootProducts() { }

  private static Polynomial<Z> chain(final int n, final Polynomial<Z> first, final Z empty) {
    Polynomial<Z> a = RING.monomial(empty, 0);
    if (n <= 0) {
      return RING.one();
    }
    Polynomial<Z> b = first;
    for (int k = 1; k < n; ++k) {
      final Polynomial<Z> c = RING.subtract(RING.multiply(X2, b), a);
      a = b;
      b = c;
    }
    return b;
  }

  private static Polynomial<Z> square(final Polynomial<Z> p) {
    return RING.multiply(p, p);
  }

  private static Polynomial<Z> roots(final int n, final Spectrum mode) {
    if (n == 0) {
      return RING.one();
    }
    switch (mode) {
      case ODD_SIN:
        return chain(n, Polynomial.create(-3, 1), Z.ONE);
      case ODD_COS:
        return chain(n, Polynomial.create(-1, 1), Z.ONE);
      case HALF_SIN:
        return chain(n - 1, X2, Z.ONE);
      case HALF_TWISTED:
        return chain(n, X2, Z.TWO);
      case TWISTED_SIN:
        return RING.add(roots(n, Spectrum.HALF_TWISTED), Polynomial.create((n & 1) == 0 ? 2 : -2));
      case CIRCLE_SIN:
        return (n & 1) == 1 ? square(roots(n / 2, Spectrum.ODD_SIN))
          : RING.multiply(square(roots(n / 2, Spectrum.HALF_SIN)), Polynomial.create(-4, 1));
      case CIRCLE_COS:
        return (n & 1) == 1 ? square(roots(n / 2, Spectrum.ODD_COS))
          : square(roots(n / 2, Spectrum.HALF_SIN)).shift(1);
      case ODD_MULTIPLES:
        return (n & 1) == 1 ? roots(n, Spectrum.CIRCLE_SIN).shift(1)
          : square(roots(n / 2, Spectrum.TWISTED_SIN));
      case DOUBLE_CIRCLE:
        return (n & 1) == 1 ? roots(n, Spectrum.CIRCLE_SIN)
          : square(roots(n / 2, Spectrum.CIRCLE_SIN)).shift(1);
      case DISTINCT_SIN:
        return roots(n / 2, (n & 1) == 1 ? Spectrum.ODD_SIN : Spectrum.HALF_SIN);
      default:
        throw new UnsupportedOperationException();
    }
  }

  private static void multiplyByX(final Polynomial<Z> p, final Z[] column) {
    final Z leading = column[column.length - 1];
    for (int j = column.length - 1; j > 0; --j) {
      column[j] = column[j - 1].subtract(leading.multiply(p.coeff(j)));
    }
    column[0] = leading.multiply(p.coeff(0)).negate();
  }

  private static Z norm(final Polynomial<Z> p, final Polynomial<Z> f) {
    final int n = p.degree();
    if (n == 0) {
      return Z.ONE;
    }
    // The resultant is the determinant of multiplication by f modulo monic p.
    final Z[] column = new Z[n];
    Arrays.fill(column, Z.ZERO);
    for (int j = f.degree(); j >= 0; --j) {
      multiplyByX(p, column);
      column[0] = column[0].add(f.coeff(j));
    }
    final Z[][] m = new Z[n][];
    for (int j = 0; j < n; ++j) {
      m[j] = column.clone();
      multiplyByX(p, column);
    }
    // Fraction-free Bareiss elimination, rather than a larger rational Sylvester matrix.
    Z previous = Z.ONE;
    for (int k = 0; k + 1 < n; ++k) {
      int pivot = k;
      while (pivot < n && m[pivot][k].isZero()) {
        ++pivot;
      }
      if (pivot == n) {
        return Z.ZERO;
      }
      final Z[] row = m[pivot];
      m[pivot] = m[k];
      m[k] = row;
      final Z diagonal = row[k];
      for (int i = k + 1; i < n; ++i) {
        final Z eliminated = m[i][k];
        for (int j = k + 1; j < n; ++j) {
          m[i][j] = m[i][j].multiply(diagonal).subtract(eliminated.multiply(row[j])).divide(previous);
        }
      }
      previous = diagonal;
    }
    return m[n - 1][n - 1].abs();
  }

  private static Polynomial<Z> substitute(final Polynomial<Z> p, final Polynomial<Z> f) {
    Polynomial<Z> v = RING.zero();
    for (int k = p.degree(); k >= 0; --k) {
      v = RING.add(RING.multiply(v, f), RING.monomial(p.coeff(k), 0));
    }
    return v;
  }

  private static Z sum(final Polynomial<Z> p, final Polynomial<Z> q, final int add) {
    return norm(p, substitute(q, Polynomial.create(-add, -1)));
  }

  /**
   * Product of all x+y+add across two spectra.
   * @param n first spectrum parameter
   * @param first first spectrum
   * @param m second spectrum parameter
   * @param second second spectrum
   * @param add common term in the sum
   * @return the product
   */
  public static Z sums(final int n, final Spectrum first, final int m, final Spectrum second, final int add) {
    return sum(roots(n, first), roots(m, second), add);
  }

  /**
   * Product of x+y over distinct unordered root pairs.
   * @param n spectrum parameter
   * @param mode spectrum
   * @return the product
   */
  public static Z distinctSums(final int n, final Spectrum mode) {
    final Polynomial<Z> p = roots(n, mode);
    return sum(p, p, 0).divide(norm(p, Polynomial.create(0, 2))).sqrt();
  }

  /**
   * Product of all x+y+add on the full circle, including the zero root.
   * @param n number of roots in each spectrum
   * @param add common term in the sum
   * @return the product
   */
  public static Z fullCircleSums(final int n, final int add) {
    final Polynomial<Z> p = roots(n, Spectrum.CIRCLE_SIN).shift(1);
    return sum(p, p, add);
  }

  private static Z products(final Polynomial<Z> p, final Polynomial<Z> q, final int sign) {
    final int d = q.degree();
    final Polynomial<Z> transformed = RING.empty();
    Z c = Z.ONE;
    // Product(16 + sign*x*y) = (-sign*x)^d Q(16/(-sign*x)).
    for (int k = 0; k <= d; ++k) {
      transformed.add(q.coeff(k).multiply(c));
      c = c.multiply(16);
    }
    final Polynomial<Z> reversed = RING.empty();
    for (int k = 0; k <= d; ++k) {
      final Z value = transformed.coeff(d - k);
      reversed.add(sign == 1 && (k & 1) == 1 ? value.negate() : value);
    }
    return norm(p, reversed);
  }

  /**
   * Product of all 16 + sign*x*y across two spectra.
   * @param n first spectrum parameter
   * @param first first spectrum
   * @param m second spectrum parameter
   * @param second second spectrum
   * @param sign 1 or -1
   * @return the product
   */
  public static Z products(final int n, final Spectrum first, final int m, final Spectrum second, final int sign) {
    return products(roots(n, first), roots(m, second), sign);
  }

  /**
   * Product of 16 + sign*x*y over distinct unordered root pairs.
   * @param n spectrum parameter
   * @param mode spectrum
   * @param sign 1 or -1
   * @return the product
   */
  public static Z distinctProducts(final int n, final Spectrum mode, final int sign) {
    final Polynomial<Z> p = roots(n, mode);
    return products(p, p, sign).divide(norm(p, Polynomial.create(16, 0, sign))).sqrt();
  }

  /**
   * Product of a univariate polynomial evaluated at the spectrum.
   * @param n spectrum parameter
   * @param mode spectrum
   * @param factor polynomial factor
   * @return the product
   */
  public static Z evaluate(final int n, final Spectrum mode, final Polynomial<Z> factor) {
    return norm(roots(n, mode), factor);
  }

  private static Polynomial<Z> interpolate(final Z[] values) {
    Polynomial<Q> f = RAT.zero();
    Polynomial<Q> binomial = RAT.one();
    for (int k = 0; k < values.length; ++k) {
      f = RAT.add(f, RAT.multiply(binomial, new Q(values[0])));
      for (int j = 0; j + k + 1 < values.length; ++j) {
        values[j] = values[j + 1].subtract(values[j]);
      }
      if (k + 1 < values.length) {
        binomial = RAT.multiply(binomial, Polynomial.create(new Q(-k, k + 1), new Q(1, k + 1)));
      }
    }
    final Polynomial<Z> result = RING.empty();
    for (int k = 0; k <= f.degree(); ++k) {
      if (!f.coeff(k).den().isOne()) {
        throw new ArithmeticException("nonintegral interpolant");
      }
      result.add(f.coeff(k).num());
    }
    return result;
  }

  /**
   * Product of x+y+z over triples from a spectrum.
   * @param n spectrum parameter
   * @param mode spectrum
   * @return the product
   */
  public static Z tripleSums(final int n, final Spectrum mode) {
    final Polynomial<Z> p = roots(n, mode);
    final Z[] values = new Z[p.degree() * p.degree() + 1];
    for (int k = 0; k < values.length; ++k) {
      values[k] = sum(p, p, k);
    }
    return norm(p, interpolate(values));
  }

  /**
   * Polynomial product of t+x^power over a spectrum.
   * @param n spectrum parameter
   * @param mode spectrum
   * @param power exponent on each root
   * @return the polynomial product in t
   */
  public static Polynomial<Z> powerProduct(final int n, final Spectrum mode, final int power) {
    final Polynomial<Z> p = roots(n, mode);
    final int d = p.degree();
    // Newton identities first find the power sums of the roots of p,
    // and then the elementary symmetric functions of their powers.
    final Z[] sums = new Z[power * d + 1];
    for (int k = 1; k < sums.length; ++k) {
      Z s = k <= d ? p.coeff(d - k).multiply(-k) : Z.ZERO;
      for (int j = 1; j <= Math.min(d, k - 1); ++j) {
        s = s.subtract(p.coeff(d - j).multiply(sums[k - j]));
      }
      sums[k] = s;
    }
    final Z[] e = new Z[d + 1];
    e[d] = Z.ONE;
    for (int k = 1; k <= d; ++k) {
      Z t = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        final Z term = e[d - k + j].multiply(sums[power * j]);
        t = (j & 1) == 1 ? t.add(term) : t.subtract(term);
      }
      e[d - k] = t.divide(k);
    }
    return Polynomial.create(e);
  }
}
