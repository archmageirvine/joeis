package irvine.oeis.a000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Pair;

/**
 * A000598 Number of rooted ternary trees with n nodes; number of n-carbon alkyl radicals C(n)H(2n+1) ignoring stereoisomers.
 * @author Sean A. Irvine
 */
public class A000598 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A000598(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A000598() {
    super(0);
  }

  private static final CycleIndex CYCLE_INDEX = SymmetricGroup.create(3).cycleIndex();
  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  protected int mN = -1;
  protected Polynomial<Q> mG = RING.zero();

  protected CycleIndex cycleIndex() {
    return CYCLE_INDEX;
  }

  protected int limit() {
    return mN;
  }

  /**
   * Polynomial associated with this sequence.
   * @return polynomial
   */
  public Polynomial<Q> g() {
    return mG;
  }

  private final List<Z> mTrees = new ArrayList<>();
  private Series<Z> mExpansion;
  private Z mOrbits;
  private Z mMissing = Z.ONE;

  /** @return the series of alkyl radicals through the current degree */
  protected Series<Z> alkylSeries() {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n < 0 ? Z.ZERO : n == 0 ? Z.ONE : mTrees.get(Math.toIntExact(n));
      }
    };
  }

  /**
   * Complete homogeneous symmetric function evaluated on alkyl radicals.
   * @param k number of radicals
   * @param nonempty exclude the empty radical
   * @return the series for an unordered group of k radicals
   */
  protected Series<Z> alkylMultisets(final int k, final boolean nonempty) {
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> t = nonempty ? ring.subtract(alkylSeries(), ring.one()) : alkylSeries();
    final List<Series<Z>> h = new ArrayList<>();
    h.add(ring.one());
    for (int i = 1; i <= k; ++i) {
      Series<Z> sum = ring.zero();
      for (int j = 1; j <= i; ++j) {
        sum = ring.add(sum, ring.multiply(h.get(i - j), ring.substitute(t, j)));
      }
      h.add(ring.divide(sum, Z.valueOf(i)));
    }
    return h.get(k);
  }

  /**
   * Dihedral cycles with two unordered radical sites per vertex.
   * @param pairs allow cycles of length two
   * @return the series for these decorated cycles
   */
  protected Series<Z> alkylRings(final boolean pairs) {
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> g = ring.shift(alkylMultisets(2, false), 1);
    final Series<Z> g2 = ring.substitute(g, 2);
    final Series<Z> two = ring.divide(ring.add(ring.square(g), g2), Z.TWO);
    // Burnside: x g'/(1-g) gives the rotational part after a totient
    // sum; a reflection fixes either one vertex or zero or two vertices.
    final Series<Z> logDerivative = ring.divide(ring.shift(ring.diff(g), 1), ring.subtract(ring.one(), g));
    final Series<Z> reflected = ring.divide(ring.add(g, two), ring.subtract(ring.one(), g2));
    return new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        if (n < 2) {
          return Z.ZERO;
        }
        Z sum = Z.ZERO;
        for (final Z d : Jaguar.factor(n).divisors()) {
          sum = sum.add(logDerivative.coeff(n / d.longValueExact()).multiply(Functions.PHI.z(d)));
        }
        final Z all = sum.divide(n).add(reflected.coeff(n)).divide2().subtract(g.coeff(n));
        return pairs ? all : all.subtract(two.coeff(n));
      }
    };
  }

  // Build the cycle-index substitution once, evaluating a new coefficient
  // on demand. The average number of fixed points is the number of orbits.
  private Series<Z> expansion(final CycleIndex index) {
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> g = alkylSeries();
    Z denominator = Z.ONE;
    for (final MultivariateMonomial m : index.values()) {
      denominator = denominator.lcm(m.getCoefficient().den());
    }
    Series<Z> sum = ring.zero();
    Q orbits = Q.ZERO;
    for (final MultivariateMonomial m : index.values()) {
      Series<Z> term = ring.one();
      for (final Map.Entry<Pair<String, Integer>, Z> e : m.entrySet()) {
        final int cycle = e.getKey().right();
        if (cycle == 1) {
          orbits = orbits.add(m.getCoefficient().multiply(e.getValue()));
        }
        term = ring.multiply(term, ring.pow(ring.substitute(g, cycle), e.getValue()));
      }
      sum = ring.add(sum, ring.multiply(term, m.getCoefficient().multiply(denominator).toZ()));
    }
    mOrbits = orbits.toZ();
    return ring.divide(sum, denominator);
  }

  @Override
  public Z next() {
    ++mN;
    final int max = limit();
    if (max != mN || mTrees.size() != mN) {
      // A height-bounded subclass can require more than the next coefficient.
      mG = RING.add(RING.one(), RING.shift(cycleIndex().apply(mG, max), 1));
      return mG.coeff(mN).toZ();
    }
    final Z t = mN == 0 ? Z.ONE : mExpansion.coeff(mN - 1);
    mTrees.add(t);
    if (mExpansion == null) {
      mExpansion = expansion(cycleIndex());
    }
    // Preserve the polynomial from the original iteration: at degree n+1
    // only paths of height n+1 are missing, with one orbit choice per edge.
    mG = RING.empty();
    for (final Z v : mTrees) {
      mG.add(new Q(v));
    }
    final Z last = mExpansion.coeff(mN).subtract(mMissing);
    if (!last.isZero()) {
      mG.add(new Q(last));
    }
    mMissing = mMissing.multiply(mOrbits);
    return t;
  }
}
