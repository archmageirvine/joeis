package irvine.oeis.a402;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.graph.Graph;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001223;

/**
 * A402879 Number of simple graphs on n unlabeled vertices whose degree sequence consists of 1 and the first n-1 prime gaps.
 * @author Sean A. Irvine
 */
public class A402879 extends ParallelGenerateGraphsSequence {

  private final Sequence mGapSequence = new A001223();
  private static int[] sGaps = {1};

  private static boolean accept(final Graph graph) {
    final int[] deg = new int[(int) graph.order()];
    for (int k = 0; k < deg.length; ++k) {
      deg[k] = (int) graph.degree(k);
    }
    Arrays.sort(deg);
    return Arrays.equals(deg, sGaps);
  }

  /** Construct the sequence. */
  public A402879() {
    super(1, 2, 0, () -> g -> accept(g) ? 1 : 0);
  }

  @Override
  protected void graphGenInit(final GenerateGraphs gg) {
    final int e = Functions.SUM.i(sGaps) / 2;
    gg.setVertices(mN);
    gg.setMinEdges(e);
    gg.setMaxEdges(e);
    gg.setMinDeg(1);
    gg.setMaxDeg(sGaps[sGaps.length - 1]);
    gg.setPruner((graph, n) -> {
      final int[] deg = new int[graph.order()];
      for (int k = 0; k < deg.length; ++k) {
        deg[k] = (int) graph.degree(k);
      }
      Arrays.sort(deg);
      // No need to check last elements, already guaranteed by max degree
      for (int k = deg.length - 2, j = sGaps.length - 2; k >= 0; --k, --j) {
        if (deg[k] > sGaps[j]) {
          return true;
        }
      }
      return false;
    });
  }

  @Override
  public Z next() {
    sGaps = Arrays.copyOf(sGaps, sGaps.length + 1);
    sGaps[sGaps.length - 1] = mGapSequence.next().intValueExact();
    Arrays.sort(sGaps);
    return super.next();
  }
}
