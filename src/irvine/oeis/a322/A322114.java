package irvine.oeis.a322;

import irvine.math.graph.ConnectedGraphTable;
import irvine.math.z.Z;
import irvine.oeis.a339.A339063;

/**
 * A322114 Regular triangle read by rows where T(n,k) is the number of unlabeled connected graphs with loops with n edges and k vertices, 1 &lt;= k &lt;= n+1.
 * @author Gregory Morse
 */
public class A322114 extends A339063 {
  private final ConnectedGraphTable mCounts;
  private final boolean mLoops;
  private final boolean mParallel;
  private int mN = -1;
  private int mK = 0;

  protected A322114(final boolean loops, final boolean parallel) {
    mCounts = new ConnectedGraphTable(loops, parallel);
    mLoops = loops;
    mParallel = parallel;
  }

  /** Construct the sequence. */
  public A322114() {
    this(true, false);
  }

  @Override
  protected boolean hasLoops() {
    return mLoops;
  }

  @Override
  protected boolean hasMultipleEdges() {
    return mParallel;
  }

  protected final void prepare(final int vertices, final int edges) {
    mCounts.prepare(vertices, edges);
  }

  protected final Z connected(final int vertices, final int edges) {
    return mCounts.count(vertices, edges);
  }

  @Override
  public Z next() {
    if (++mK > mN + 1) {
      ++mN;
      mK = 1;
      prepare(mN + 1, mN);
    }
    return connected(mK, mN);
  }
}
