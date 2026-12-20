package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.a307.A307670;

/**
 * A301575 Circumference of the n X n antelope graph.
 * @author Georg Fischer
 */
public class A301575 extends A307670 {

  private int mN = 6;
  private int[][] mAdj;
  private int[] mDegree;
  private int[] mRemoved;
  private int mTop;
  private int mBest;
  private int mStart;

  /** Construct the sequence. */
  public A301575() {
    setOffset(7);
  }

  private void remove(final int v) {
    mRemoved[mTop++] = v;
    for (final int w : mAdj[v]) {
      --mDegree[w];
    }
    mDegree[v] -= mAdj[v].length + 2;
  }

  private void prune(final int v) {
    final int top = mTop;
    remove(v);
    for (int j = top; j < mTop; ++j) {
      for (final int u : mAdj[mRemoved[j]]) {
        if (mDegree[u] >= 0 && mDegree[u] < 2) {
          remove(u);
        }
      }
    }
  }

  private void restore(final int top) {
    while (mTop > top) {
      final int v = mRemoved[--mTop];
      mDegree[v] += mAdj[v].length + 2;
      for (final int w : mAdj[v]) {
        ++mDegree[w];
      }
    }
  }

  private void search(final int v, final int length) {
    for (final int w : mAdj[v]) {
      if (w == mStart) {
        if (length > 2) {
          mBest = Math.max(mBest, length);
        }
      } else if (mDegree[w] > 0) {
        final int top = mTop;
        // Internal path vertices cannot be used again. The two endpoints
        // need only one remaining neighbor; every other vertex needs two.
        ++mDegree[w];
        prune(v);
        if (mDegree[w] > 0 && mDegree[mStart] > 0 && length - 1 + mAdj.length - mTop > mBest) {
          search(w, length + 1);
        }
        restore(top);
        --mDegree[w];
      }
    }
  }

  @Override
  public Z next() {
    mAdj = antelopeGraph(++mN);
    mDegree = new int[mAdj.length];
    mRemoved = new int[mAdj.length];
    mTop = 0;
    mBest = 0;
    for (int k = 0; k < mAdj.length; ++k) {
      mDegree[k] = mAdj[k].length;
    }
    // Assign each cycle to the first of its vertices chosen as a start.
    while (mAdj.length - mTop > mBest) {
      mStart = 0;
      for (int k = 1; k < mAdj.length; ++k) {
        if (mDegree[k] > mDegree[mStart]) {
          mStart = k;
        }
      }
      if (mDegree[mStart] < 2) {
        break;
      }
      for (final int v : mAdj[mStart]) {
        if (mDegree[v] >= 2) {
          ++mDegree[v];
          ++mDegree[mStart];
          search(v, 2);
          --mDegree[mStart];
          --mDegree[v];
        }
      }
      prune(mStart);
    }
    return Z.valueOf(mBest);
  }
}
