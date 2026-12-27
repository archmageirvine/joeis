package irvine.oeis.a012;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A012264 Number of real roots of x - x^3/3! + x^5/5! - ... + (-1)^n*x^(2n+1)/(2n+1)!.
 * @author Sean A. Irvine
 */
public class A012264 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private int mN = -1;

  static List<Polynomial<Q>> sturmList(final Polynomial<Q> p) {
    final List<Polynomial<Q>> sturm = new ArrayList<>();
    Polynomial<Q> a = p;
    Polynomial<Q> b = RING.diff(a);
    sturm.add(a);
    sturm.add(b);
    while (b.degree() > 0) {
      while (a.degree() >= b.degree()) {
        final Q q = a.leadingCoeff().divide(b.leadingCoeff());
        a = RING.subtract(a, RING.multiply(b, q).shift(a.degree() - b.degree()));
      }
      if (RING.isZero(a)) {
        break;
      }
      final Polynomial<Q> r = RING.negate(a);
      sturm.add(r);
      a = b;
      b = r;
    }
    return sturm;
  }

  private int variations(final Z[] p) {
    int count = 0;
    int sign = 0;
    for (final Z c : p) {
      if (!c.isZero()) {
        if (sign != 0 && c.signum() != sign) {
          ++count;
        }
        sign = c.signum();
      }
    }
    return count;
  }

  // Shift p by one and scale the variable by two.
  private void translate(final Z[] p) {
    for (int i = p.length - 2; i >= 0; --i) {
      for (int j = i; j + 1 < p.length; ++j) {
        p[j] = p[j].add(p[j + 1]);
      }
    }
    for (int i = 1; i < p.length; ++i) {
      p[i] = p[i].shiftLeft(i);
    }
  }

  private int positive(final Z[] p, final int depth) {
    final int changes = variations(p);
    if (changes < 2) {
      return changes;
    }
    if (depth == 32) {
      // Fall back to Sturm if a multiple root prevents isolation.
      final Polynomial<Q> f = RING.empty();
      for (final Z z : p) {
        if (!z.isZero() || f.size() != 0) {
          f.add(new Q(z));
        }
      }
      int sum = 0;
      int atZero = 0;
      int atInfinity = 0;
      for (final Polynomial<Q> q : sturmList(f)) {
        if (!q.coeff(0).isZero()) {
          final int sign = q.coeff(0).signum();
          if (atZero == -sign) {
            ++sum;
          }
          atZero = sign;
        }
        final int sign = q.leadingCoeff().signum();
        if (atInfinity == -sign) {
          --sum;
        }
        atInfinity = sign;
      }
      return sum;
    }
    // Split at 1. Substituting 1+2x covers the right interval;
    // applying the same substitution to the reciprocal covers the left.
    final Z[] reciprocal = new Z[p.length];
    for (int i = 0; i < p.length; ++i) {
      reciprocal[i] = p[p.length - 1 - i];
    }
    translate(p);
    translate(reciprocal);
    return (p[0].isZero() ? 1 : 0) + positive(p, depth + 1) + positive(reciprocal, depth + 1);
  }

  @Override
  public Z next() {
    // Remove x and count positive roots in x^2 by Descartes' rule.
    final Z[] p = new Z[++mN + 1];
    p[mN] = Z.ONE;
    for (int i = mN; i > 0; --i) {
      p[i - 1] = p[i].multiply(-2L * i).multiply(2L * i + 1);
    }
    return Z.valueOf(1 + 2L * positive(p, 0));
  }
}
