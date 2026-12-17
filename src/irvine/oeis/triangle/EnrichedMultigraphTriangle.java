package irvine.oeis.triangle;

import java.util.function.IntFunction;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Multigraphs with labeled edges and unlabeled nonisolated vertices,
 * by number of vertices. Labels on parallel edges of one color form
 * a block carrying a structure of the specified species.
 * @author Gregory Morse
 */
public class EnrichedMultigraphTriangle extends BaseTriangle {

  private final int mEdges;
  private final int mArcs;
  private final int mLoops;
  private final IntFunction<Z> mSpecies;

  /**
   * Construct the triangle.
   * @param edges colors of undirected edges
   * @param arcs colors of arcs
   * @param loops colors of loops
   * @param species structures on a nonempty label block
   */
  protected EnrichedMultigraphTriangle(final int edges, final int arcs, final int loops, final IntFunction<Z> species) {
    super(0, 0, 0, n -> n == 0 ? 1 : 2 * n - (loops == 0 ? 1 : 0));
    mEdges = edges;
    mArcs = arcs;
    mLoops = loops;
    mSpecies = species;
  }

  private final MemoryFunctionInt2<Z> mBlocks = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int i = 1; i <= n - k + 1; ++i) {
        sum = sum.add(Binomial.binomial(n - 1, i - 1).multiply(mSpecies.apply(i)).multiply(get(n - i, k - 1)));
      }
      return sum;
    }
  };

  // Inject the k blocks into distinct slots on v labeled vertices,
  // excluding unused vertices by inclusion-exclusion.
  private final MemoryFunctionInt2<Q> mLabelled = new MemoryFunctionInt2<>() {
    @Override
    protected Q compute(final int k, final int v) {
      Z sum = Z.ZERO;
      for (int i = 0; i <= v; ++i) {
        final long slots = (long) i * (i - 1) / 2 * (mEdges + 2L * mArcs) + (long) i * mLoops;
        final Z term = Binomial.binomial(v, i).multiply(Binomial.binomial(slots, k));
        sum = ((v - i) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
      return new Q(sum.multiply(Functions.FACTORIAL.z(k)), Functions.FACTORIAL.z(v));
    }
  };

  // Swapping the ends of an isolated pair fixes every edge label, even
  // if several colors occur. A marked pair carries a nonempty injection
  // of blocks into colors and has weight 1/2 for the endpoint swap.
  private final MemoryFunctionInt2<Q> mPairs = new MemoryFunctionInt2<>() {
    @Override
    protected Q compute(final int k, final int pairs) {
      if (pairs == 0) {
        return k == 0 ? Q.ONE : Q.ZERO;
      }
      Q sum = Q.ZERO;
      for (int t = 1; t <= Math.min(k, mEdges); ++t) {
        final Z colors = Binomial.binomial(mEdges, t).multiply(Functions.FACTORIAL.z(t));
        sum = sum.add(get(k - t, pairs - 1).multiply(colors).multiply(Binomial.binomial(k - 1, t - 1)));
      }
      return sum.divide(2);
    }
  };

  private Z supports(final int k, final int v) {
    // Dividing by v! gives weight 1/2 for every isolated pair.
    // Restore the other half by marking a subset of such pairs.
    Q sum = mLabelled.get(k, v);
    for (int i = 1; mEdges != 0 && i <= Math.min(k, v / 2); ++i) {
      for (int r = i; r <= Math.min(k, i * mEdges); ++r) {
        sum = sum.add(mLabelled.get(k - r, v - 2 * i).multiply(mPairs.get(r, i)).multiply(Binomial.binomial(k, r)));
      }
    }
    return sum.toZ();
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final int v = k + (mLoops == 0 ? 2 : 1);
    Z sum = Z.ZERO;
    for (int j = (v + 1) / 2; j <= n; ++j) {
      sum = sum.add(mBlocks.get(n, j).multiply(supports(j, v)));
    }
    return sum;
  }
}
