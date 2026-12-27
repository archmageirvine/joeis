package irvine.math.polynomial;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Norms in quotients of the integral polynomial ring by a monic polynomial.
 * @author Gregory Morse
 */
public final class PolynomialNorm {

  private PolynomialNorm() { }

  // Multiply by x and add c, reducing modulo the monic polynomial.
  private static void step(final Polynomial<Z> mod, final Z[] r, final Z c) {
    final Z lead = r[r.length - 1];
    for (int j = r.length - 1; j >= 0; --j) {
      r[j] = (j == 0 ? c : r[j - 1]).subtract(lead.multiply(mod.coeff(j)));
    }
  }

  /**
   * Product of the values of a polynomial over the roots of a monic polynomial,
   * counted with multiplicity.
   * @param mod monic polynomial of positive degree
   * @param p polynomial to evaluate
   * @return determinant of multiplication by p modulo mod
   */
  public static Z norm(final Polynomial<Z> mod, final Polynomial<Z> p) {
    final int n = mod.degree();
    if (n <= 0 || !Z.ONE.equals(mod.coeff(n))) {
      throw new IllegalArgumentException();
    }
    final Z[] r = new Z[n];
    Arrays.fill(r, Z.ZERO);
    for (int k = p.degree(); k >= 0; --k) {
      step(mod, r, p.coeff(k));
    }
    final Z[][] m = new Z[n][];
    for (int k = 0; k < n; ++k) {
      m[k] = r.clone();
      step(mod, r, Z.ZERO);
    }
    return determinant(m);
  }

  // Fraction-free Bareiss elimination, as in IntegerUtils.det but with Z entries.
  private static Z determinant(final Z[][] m) {
    Z prev = Z.ONE;
    boolean negate = false;
    for (int k = 0; k < m.length - 1; ++k) {
      int pivot = k;
      while (pivot < m.length && m[pivot][k].isZero()) {
        ++pivot;
      }
      if (pivot == m.length) {
        return Z.ZERO;
      }
      if (pivot != k) {
        final Z[] tmp = m[k];
        m[k] = m[pivot];
        m[pivot] = tmp;
        negate = !negate;
      }
      for (int i = k + 1; i < m.length; ++i) {
        for (int j = k + 1; j < m.length; ++j) {
          m[i][j] = m[k][k].multiply(m[i][j]).subtract(m[i][k].multiply(m[k][j])).divide(prev);
        }
      }
      prev = m[k][k];
    }
    final Z det = m[m.length - 1][m.length - 1];
    return negate ? det.negate() : det;
  }
}
