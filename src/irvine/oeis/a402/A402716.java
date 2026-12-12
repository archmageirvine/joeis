package irvine.oeis.a402;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import irvine.math.graph.Graph;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;

/**
 * A402716 Minimum, over all connected graphs G on n vertices, of the number of nonzero terms in 1 - Product_{uv} (1 - x_u*x_v) reduced modulo x_i^2 = x_i, where the product is over the edges uv of G.
 * @author Sean A. Irvine
 */
public class A402716 extends ParallelGenerateGraphsSequence {

  private static final AtomicLong MIN = new AtomicLong();

  private static Z enumerateSubsets(final int v, final BitSet s, final BitSet[] closed, final Map<BitSet, Z> memo, final int n) {
    if (v == n) {
      return !s.isEmpty() && independenceAtMinusOne(s, closed, memo).signum() != 0 ? Z.ONE : Z.ZERO;
    }
    // Exclude v
    final Z a = enumerateSubsets(v + 1, s, closed, memo, n);
    // Include v
    s.set(v);
    final Z b = enumerateSubsets(v + 1, s, closed, memo, n);
    s.clear(v);
    return a.add(b);
  }

  /**
   * Evaluate the independence polynomial of G[S] at -1.
   */
  private static Z independenceAtMinusOne(final BitSet s, final BitSet[] closed, final Map<BitSet, Z> memo) {
    final BitSet key = (BitSet) s.clone();
    final Z cached = memo.get(key);
    if (cached != null) {
      return cached;
    }
    // Choose any vertex in S.
    final int v = s.nextSetBit(0);
    // G[S] - v.
    final BitSet without = (BitSet) s.clone();
    without.clear(v);
    // G[S] - N[v].
    final BitSet with = (BitSet) s.clone();
    with.andNot(closed[v]);
    // I(G[S], -1) = I(G[S]-v, -1) - I(G[S]-N[v], -1).
    final Z result = independenceAtMinusOne(without, closed, memo).subtract(independenceAtMinusOne(with, closed, memo));
    memo.put(key, result);
    return result;
  }

  /**
   * Counts the nonzero terms in the idempotent edge polynomial.
   * @param g the graph
   */
  public static Z countNonzeroTerms(final Graph g) {
    final int n = g.order();
    // Closed neighbourhoods
    final BitSet[] closed = new BitSet[n];
    for (int v = 0; v < n; ++v) {
      closed[v] = new BitSet(n);
      closed[v].set(v);
      for (int w = 0; w < n; ++w) {
        if (g.isAdjacent(v, w)) {
          closed[v].set(w);
        }
      }
    }
    // Memoized independence polynomial evaluated at -1
    final Map<BitSet, Z> memo = new HashMap<>();
    memo.put(new BitSet(), Z.ONE);
    return enumerateSubsets(0, new BitSet(n), closed, memo, n);
  }

  private static boolean accept(final Graph graph) {
    final Z cnt = countNonzeroTerms(graph);
    MIN.accumulateAndGet(cnt.longValueExact(), Math::min);
    return true;
  }

  /** Construct the sequence. */
  public A402716() {
    super(0, 1, 0, () -> g -> accept(g) ? 1 : 0);
  }

  @Override
  protected void graphGenInit(final GenerateGraphs gg) {
    gg.setVertices(mN);
    gg.setMinEdges(mN - 1);
    gg.setMaxEdges(mN * (mN - 1) / 2);
    gg.setConnectionLevel(1);
  }

  @Override
  public Z next() {
    MIN.set(Long.MAX_VALUE);
    super.next();
    return Z.valueOf(MIN.get());
  }
}
