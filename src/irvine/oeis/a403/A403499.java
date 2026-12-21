package irvine.oeis.a403;

import java.util.concurrent.atomic.AtomicLong;

import irvine.math.graph.Graph;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;
import irvine.oeis.a402.A402716;

/**
 * A403499 Maximum number of nonzero terms in the expansion of 1 - Product_{uv} (1 - x_u*x_v) reduced modulo x_i^2 = x_i, where the product is over the edges uv of G and the maximum is over all planar graphs G on n vertices.
 * @author Sean A. Irvine
 */
public class A403499 extends ParallelGenerateGraphsSequence {

  private static final AtomicLong MAX = new AtomicLong();

  private static boolean accept(final Graph graph) {
    final Z cnt = A402716.countNonzeroTerms(graph);
    MAX.accumulateAndGet(cnt.longValueExact(), Math::max);
    return true;
  }

  /** Construct the sequence. */
  public A403499() {
    super(0, 1, 0, () -> g -> accept(g) ? 1 : 0);
  }

  @Override
  protected void graphGenInit(final GenerateGraphs gg) {
    gg.setVertices(mN);
    gg.setMinEdges(mN - 1);
    gg.setMaxEdges(mN * (mN - 1) / 2);
    gg.setConnectionLevel(1);
    gg.setPruner((g, n) -> !g.isPlanar());
  }

  @Override
  public Z next() {
    MAX.set(0);
    super.next();
    return Z.valueOf(MAX.get());
  }
}
