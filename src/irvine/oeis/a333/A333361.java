package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a052.A052107;

/**
 * A333361 Array read by antidiagonals: T(n,k) is the number of directed loopless multigraphs with n arcs and k vertices.
 * @author Sean A. Irvine
 */
public class A333361 extends A052107 {

  /** Construct the sequence. */
  public A333361() {
    super(0);
  }

  // After Andrew Howroyd

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;
  private int mM = 0;

  protected Polynomial<Z> edgesPoly(final int[] v, final int degree) {
    final int[] orbits = new int[degree + 1];
    for (int i = 1; i < v.length; ++i) {
      for (int j = 0; j < i; ++j) {
        final int g = Functions.GCD.i(v[i], v[j]);
        final int u = v[i] * v[j] / g;
        if (u <= degree) {
          orbits[u] += 2 * g;
        }
      }
    }
    for (final int j : v) {
      if (j <= degree) {
        orbits[j] += j - 1;
      }
    }
    Polynomial<Z> prod = RING.one();
    for (int j = 1; j <= degree; ++j) {
      if (orbits[j] != 0) {
        prod = RING.multiply(prod, RING.pow(RING.oneMinusXToTheN(j), orbits[j], degree), degree);
      }
    }
    return prod;
  }

  protected Polynomial<Z> g(final int n, final int degree) {
    // A graph with at most degree arcs has at most 2*degree nonisolated vertices.
    if (n > 2L * degree) {
      return g(2 * degree, degree);
    }
    if (n <= 0) {
      return RING.one();
    }
    Polynomial<Z> s = RING.zero();
    final IntegerPartition part = new IntegerPartition(n);
    int[] p;
    while ((p = part.next()) != null) {
      final Polynomial<Z> fixed = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.inverse(edgesPoly(p, degree)), degree);
      s = RING.add(s, RING.multiply(fixed, IntegerPartition.permCount(p)));
    }
    final Z f = Functions.FACTORIAL.z(n);
    s.replaceAll(c -> c.divide(f));
    return s;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return g(mN - mM, mM).coeff(mM);
  }
}
