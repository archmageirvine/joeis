package irvine.oeis.a003;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A003447 Number of nonequivalent dissections of an n-gon into n-3 polygons by nonintersecting diagonals rooted at a cell up to rotation and reflection.
 * @author Sean A. Irvine
 */
public class A003447 extends A003442 {

  // Following the formulation given in the Lisonek paper.

  protected static final Q QUARTER = Q.ONE_QUARTER;

  // R = z V(x^2,z^2)/(1 - V(x^2,z^2)). By Lagrange inversion,
  // [x^(2m) z^i] R^k = k/m binom(m,k+j) binom(m+j-1,j), j=(i-k)/2.
  // Sum these coefficients with weights 1, k+1 or k, respectively.
  private Z powers(final int m, final int i, final int shift) {
    if (m < 0 || i < 0) {
      return Z.ZERO;
    }
    if (i == 0) {
      return m == 0 && shift != 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, i - m); 2 * j < i; ++j) {
      final int k = i - 2 * j;
      final long weight = shift < 0 ? 1 : k + shift;
      sum = sum.add(Binomial.binomial(m, i - j).multiply(Binomial.binomial(m + j - 1, j)).multiply(k * weight));
    }
    return sum.isZero() ? Z.ZERO : sum.divide(m);
  }

  // T = (1+x)/(1-R) - 1.
  protected Polynomial<Q> t(final int i, final int n) {
    final Polynomial<Q> p = RING.empty();
    for (int k = 0; k <= n; ++k) {
      Z c = i == 0 && k == 0 ? Z.ZERO : powers(k / 2, i, -1);
      if (k == n && (i & 1) == 1) {
        // As in the original branch series, a single R uses powers below the cutoff.
        c = c.subtract(mV.v((i + 1) / 2, n / 2)).subtract(mV.v((i - 1) / 2, n / 2));
      }
      p.add(new Q(c));
    }
    return p;
  }

  protected Polynomial<Q> t2(final int i, final int n) {
    final Polynomial<Q> p = RING.empty();
    for (int k = 0; k <= n; ++k) {
      Z c = squared(i, k, 1).subtract(powers(k / 2, i, -1).multiply2());
      if (i == 0 && k == 0) {
        c = c.add(1);
      }
      p.add(new Q(c));
    }
    return p;
  }

  private Z squared(final int i, final int n, final int shift) {
    final Z c = powers(n / 2, i, shift);
    return (n & 1) == 1 ? c.multiply2() : c.add(powers(n / 2 - 1, i, shift));
  }

  // Reflection contribution: R (1+x)^2/(1-R)^2 - z V(x^2,z^2).
  Z dihedral(final int i, final int n) {
    if (i < 1 || n < i + 2) {
      return Z.ZERO;
    }
    final Z v = (n & 1) == 0 && (i & 1) == 1 ? mV.v((i - 1) / 2, n / 2) : Z.ZERO;
    return rooted(i, n).multiply2().add(squared(i, n, 0)).subtract(v).divide(4);
  }

  protected Polynomial<Q> smallF(final int i, final int n) {
    final Polynomial<Q> p = RING.empty();
    for (int k = 0; k <= n; ++k) {
      p.add(new Q(dihedral(i, k)));
    }
    return p;
  }

  protected int mN = 0;

  protected int s() {
    return mN + 3;
  }

  protected int r() {
    return mN;
  }

  @Override
  public Z next() {
    ++mN;
    return dihedral(r(), s());
  }
}
