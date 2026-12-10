package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.graph.GraphUtils;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;
import irvine.oeis.Sequence2;

/**
 * A402548 Triangle read by rows: T(n, k) is the number of unlabeled connected cubic simple graphs on 2*n vertices with burning number k, for n &gt;= 2 and k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A402548 extends Sequence2 {

  private int mN = 2;
  private int mM = 0;
  private int mL = 0;
  private Z[] mCounts = null;
  private Object[] mLocks = null; // Used for safe parallelism

  @Override
  public Z next() {
    if (++mM > mL) {
      mN += 2;
      mM = 1;
      mCounts = new Z[Functions.CEIL_SQRT.i(mN) + 1];
      mLocks = new Object[mCounts.length];
      for (int k = 1; k < mCounts.length; ++k) {
        mLocks[k] = new Object();
        mCounts[k] = Z.ZERO;
      }
      new ParallelGenerateGraphsSequence(mN, mN - 1, 0, 0, () -> graph -> {
        final int burning = GraphUtils.burningNumber(graph);
        synchronized (mLocks[burning]) {
          mCounts[burning] = mCounts[burning].add(1);
        }
        return 1;
      }) {
        @Override
        protected void graphGenInit(final GenerateGraphs gg) {
          gg.setVertices(mN);
          gg.setMinEdges(mN - 1);
          gg.setMaxEdges(mN * (mN - 1) / 2);
          gg.setMinDeg(3);
          gg.setMaxDeg(3);
          gg.setConnectionLevel(1);
        }
      }.next();
      mL = mCounts.length - 1;
      while (mCounts[mL].isZero()) {
        --mL;
      }
      //System.out.println(mN + " " + Arrays.toString(mCounts));
    }
    return mCounts[mM];
  }
}
