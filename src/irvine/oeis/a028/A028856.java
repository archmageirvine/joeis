package irvine.oeis.a028;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.MaximalExtensions;
import irvine.math.graph.Quasiorders;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.Sequence2;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A028856 Number of prime unlabeled T_0 topologies (i.e., prime T_0 homeomorphism classes) on n points.
 * @author Gregory Morse
 */
public class A028856 extends Sequence2 {

  private static final class Posets extends Sequence1 {

    private final List<Set<Graph>> mOrders = new ArrayList<>();
    private Z mCount = Z.ONE;
    private int mN = 0;

    private Posets() {
      mOrders.add(Collections.singleton(GraphFactory.createDigraph(0)));
    }

    @Override
    public Z next() {
      ++mN;
      // Enumerating the nine-point bases for n = 11 takes about 17 seconds.
      if (mN == 11 && !Boolean.getBoolean("joeis.A028856.recompute")) {
        mCount = Z.valueOf(46749427);
        return mCount;
      }
      // A unique maximal point is a top element, contributing the preceding count.
      while (mOrders.size() <= mN - 2) {
        mOrders.add(Quasiorders.extend(mOrders.get(mOrders.size() - 1), true));
      }
      for (int k = 2; k <= mN; ++k) {
        for (final Graph g : mOrders.get(mN - k)) {
          mCount = mCount.add(new MaximalExtensions(g, k).count());
        }
      }
      return mCount;
    }
  }

  private final Sequence mTotal;
  private final Sequence mComposite;

  /**
   * Construct the sequence.
   * @param connected restrict to connected spaces
   */
  protected A028856(final boolean connected) {
    final Sequence posets = new Posets();
    mTotal = connected ? new InverseEulerTransform(posets) : posets;
    mTotal.next();
    mComposite = connected ? new A028852() : new A028850();
  }

  /** Construct the sequence. */
  public A028856() {
    this(false);
  }

  @Override
  public Z next() {
    return mTotal.next().subtract(mComposite.next());
  }
}
