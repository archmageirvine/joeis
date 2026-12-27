package irvine.oeis.a057;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A057273 Triangle T(n,k) of the number of strongly connected digraphs on n labeled nodes and with k arcs, k=0..n*(n-1).
 * @author Sean A. Irvine
 */
public class A057273 extends Sequence1 {

  // After Andrew Howroyd

  protected static final PolynomialRing<Q> RING_Y = new PolynomialRing<>("y", Rationals.SINGLETON);
  protected static final PolynomialRing<Polynomial<Q>> RING = new PolynomialRing<>(RING_Y);

  protected static final PolynomialRing<Z> ARCS = new PolynomialRing<>("y", Integers.SINGLETON);
  private final List<Polynomial<Z>> mInverse = new ArrayList<>();
  private final List<Polynomial<Z>> mStrong = new ArrayList<>();

  {
    mInverse.add(ARCS.one());
    mStrong.add(ARCS.zero());
  }

  private int mN = 0;
  private int mM = 0;
  private Polynomial<Z> mRow;

  private Polynomial<Polynomial<Q>> z(final Polynomial<Polynomial<Q>> p, final Function<Integer, Polynomial<Q>> f) {
    final int n = p.degree();
    final Polynomial<Polynomial<Q>> sum = RING.empty();
    for (int k = 0; k <= n; ++k) {
      sum.add(f.apply(k));
    }
    return RING.hadamardMultiply(p, sum);
  }

  protected Polynomial<Polynomial<Q>> g(final Polynomial<Q> e, final Polynomial<Polynomial<Q>> p, final int m) {
    final SeriesRing<Q> ring = SeriesRing.SQ;
    return z(p, k -> ring.toPolynomial(ring.divide(ring.one(), ring.create(RING_Y.pow(e, (long) k * (k - 1) / 2, m))), m));
  }

  protected Polynomial<Polynomial<Q>> u(final Polynomial<Q> e, final Polynomial<Polynomial<Q>> p, final int m) {
    return z(p, k -> RING_Y.pow(e, (long) k * (k - 1) / 2, m));
  }

  protected Polynomial<Polynomial<Q>> digraphEgf(final int n, final int m, final Polynomial<Q> e) {
    final Polynomial<Polynomial<Q>> sum = RING.empty();
    Q kf = Q.ONE;
    for (int k = 0; k <= n; ++k) {
      if (k > 1) {
        kf = kf.multiply(k);
      }
      sum.add(RING_Y.multiply(RING_Y.pow(e, (long) k * (k - 1), m), kf.reciprocal()));
    }
    return sum;
  }

  protected Polynomial<Polynomial<Q>> strongD(final int n, final int m, final Polynomial<Q> e) {
    // Invert the graphic generating function, undo its normalization,
    // and take minus the logarithm. Keep every product truncated in y.
    final Polynomial<Polynomial<Q>> graph = g(e, digraphEgf(n, m, e), m);
    final Polynomial<Polynomial<Q>> inv = RING.empty();
    inv.add(RING_Y.one());
    for (int k = 1; k <= n; ++k) {
      Polynomial<Q> t = RING_Y.zero();
      for (int j = 1; j <= k; ++j) {
        t = RING_Y.subtract(t, RING_Y.multiply(graph.coeff(j), inv.coeff(k - j), m));
      }
      inv.add(t);
    }
    final Polynomial<Polynomial<Q>> b = u(e, inv, m);
    final Polynomial<Polynomial<Q>> s = RING.empty();
    s.add(RING_Y.zero());
    for (int k = 1; k <= n; ++k) {
      Polynomial<Q> t = RING_Y.negate(b.coeff(k));
      for (int j = 1; j < k; ++j) {
        final Polynomial<Q> p = RING_Y.multiply(s.coeff(j), b.coeff(k - j), m);
        t = RING_Y.subtract(t, RING_Y.multiply(p, new Q(j, k)));
      }
      s.add(t);
    }
    return s;
  }

  // For ordinary labeled digraphs the graphic generating function has
  // coefficients (1+y)^C(n,2)/n!. Undoing that normalization after
  // inversion gives B = exp(-S), with S the strongly connected e.g.f.
  Polynomial<Z> strong(final int n) {
    return strong(n, n * (n - 1));
  }

  private int mLimit = 1;

  // Choose arcs internal to a block of j vertices, and arcs from the block
  // to the other n-j vertices.
  protected Polynomial<Z> blockArcs(final int n, final int j, final int m) {
    final long edges = (long) j * (n - 1);
    final Polynomial<Z> p = ARCS.empty();
    Z c = Z.ONE;
    p.add(c);
    for (int k = 1; k <= Math.min(edges, m); ++k) {
      c = c.multiply(edges - k + 1).divide(k);
      p.add(c);
    }
    return p;
  }

  protected Polynomial<Z> strong(final int n, final int arcs) {
    if (arcs > mLimit) {
      // Only rows that could have exceeded the old arc bound need recomputing.
      int k = mStrong.size();
      while (k > 1 && (long) (k - 1) * (k - 2) > mLimit) {
        mStrong.remove(--k);
        mInverse.remove(k);
      }
      mLimit = Math.max(2 * mLimit, arcs);
    }
    while (mStrong.size() <= n) {
      final int k = mStrong.size();
      Polynomial<Z> b = ARCS.zero();
      for (int j = 1; j <= k; ++j) {
        final Polynomial<Z> p = blockArcs(k, j, mLimit);
        b = ARCS.subtract(b, ARCS.multiply(ARCS.multiply(p, mInverse.get(k - j), mLimit), Binomial.binomial(k, j)));
      }
      mInverse.add(b);
      Polynomial<Z> s = ARCS.negate(b);
      for (int j = 1; j < k; ++j) {
        final Polynomial<Z> term = ARCS.multiply(mStrong.get(j), mInverse.get(k - j), mLimit);
        s = ARCS.subtract(s, ARCS.multiply(term, Binomial.binomial(k - 1, j - 1)));
      }
      mStrong.add(s);
    }
    return mStrong.get(n);
  }

  Polynomial<Z> inverse(final int n) {
    strong(n);
    return mInverse.get(n);
  }

  // Mark a component of B = exp(-S) by forming S B.
  Polynomial<Z> marked(final int n) {
    Polynomial<Z> sum = ARCS.zero();
    for (int k = 1; k <= n; ++k) {
      final Polynomial<Z> t = ARCS.multiply(strong(k), inverse(n - k));
      sum = ARCS.add(sum, ARCS.multiply(t, Binomial.binomial(n, k)));
    }
    return sum;
  }

  Polynomial<Z> initially(final int n) {
    Polynomial<Z> sum = ARCS.zero();
    for (int k = 1; k <= n; ++k) {
      final Polynomial<Z> p = ARCS.pow(ARCS.onePlusXToTheN(1), (long) (n - k) * (n - 1));
      sum = ARCS.add(sum, ARCS.multiply(ARCS.multiply(p, marked(k)), Binomial.binomial(n, k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN - 1)) {
      mRow = strong(++mN);
      mM = 0;
    }
    return mRow.coeff(mM);
  }
}
