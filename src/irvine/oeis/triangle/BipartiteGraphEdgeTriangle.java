package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunction1;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Labeled bipartite graphs classified by their number of edges.
 * @author Gregory Morse
 */
public class BipartiteGraphEdgeTriangle extends BaseTriangle {

  /** Requirements on the color classes and connectedness. */
  public enum Mode {
    /** Retain the colors, even if a color is unused. */
    COLORED,
    /** Require both labeled colors to occur. */
    BOTH_COLORS,
    /** Require both colors, identified under simultaneous color exchange. */
    UNNAMED_COLORS,
    /** Count connected graphs, forgetting the colors. */
    CONNECTED,
    /** Forget the colors independently in each connected component. */
    ALL
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> ONE_PLUS_X = Polynomial.create(1, 1);
  private final Mode mMode;
  private final MemoryFunction1<Polynomial<Z>> mPower = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      return n == 0 ? RING.one() : RING.multiply(get(n - 1), ONE_PLUS_X);
    }
  };
  private final MemoryFunction1<Polynomial<Z>> mColored = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      Polynomial<Z> sum = RING.zero();
      for (int k = 0; k <= n; ++k) {
        sum = RING.add(sum, RING.multiply(mPower.get(k * (n - k)), Binomial.binomial(n, k)));
      }
      return sum;
    }
  };
  private final MemoryFunction1<Polynomial<Z>> mConnected = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n == 0) {
        return RING.zero();
      }
      Polynomial<Z> sum = mColored.get(n);
      for (int k = 1; k < n; ++k) {
        final Polynomial<Z> p = RING.multiply(get(k), mColored.get(n - k));
        sum = RING.subtract(sum, RING.multiply(p, Binomial.binomial(n - 1, k - 1).multiply2()));
      }
      final List<Z> coefficients = new ArrayList<>();
      for (int k = 0; k <= sum.degree(); ++k) {
        coefficients.add(sum.coeff(k).divide2());
      }
      return RING.create(coefficients);
    }
  };
  private final MemoryFunction1<Polynomial<Z>> mAll = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n == 0) {
        return RING.one();
      }
      Polynomial<Z> sum = RING.zero();
      for (int k = 1; k <= n; ++k) {
        final Polynomial<Z> p = RING.multiply(mConnected.get(k), get(n - k));
        sum = RING.add(sum, RING.multiply(p, Binomial.binomial(n - 1, k - 1)));
      }
      return sum;
    }
  };

  /**
   * Choose the first size and the convention for coloring and connectivity.
   * @param offset sequence offset
   * @param start first number of vertices
   * @param mode counting convention
   */
  protected BipartiteGraphEdgeTriangle(final int offset, final int start, final Mode mode) {
    super(offset, start, 0, n -> (n + start) * (n + start) / 4 + 1);
    mMode = mode;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    switch (mMode) {
      case CONNECTED:
        return mConnected.get(n).coeff(k);
      case ALL:
        return mAll.get(n).coeff(k);
      default:
        final Z colored = mColored.get(n).coeff(k);
        if (mMode == Mode.COLORED) {
          return colored;
        }
        final Z both = k == 0 ? colored.subtract(2) : colored;
        return mMode == Mode.UNNAMED_COLORS ? both.divide2() : both;
    }
  }
}
