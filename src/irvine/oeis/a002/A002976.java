package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002976 Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
 * @author Bert Dobbelaere (original C++)
 * @author Sean A. Irvine (Java port)
 */
public class A002976 extends AbstractSequence {

  // Comment from the C++ version: https://oeis.org/A002976/a002976.cpp.txt
  // C++ program by Bert Dobbelaere to compute the following sequences:
  // A002976 - Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
  // A006142 - Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
  // A006143 - Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
  // A006144 - Number of certain self-avoiding walks with n steps on square lattice (see reference for precise definition).
  // ref: https://dx.doi.org/10.1016/0097-3165(72)90024-6
  //
  // The program is rather complex because of optimisations and restrictions imposed by the sequence definitions.
  //
  // As a testimony to how much computing hardware has changed:
  // this single core program runs about 100000 times faster on an AMD Ryzen 7 5700G than
  // the original implementation (written in the Mapcap language) on the Maniac II.

  private int mK = 3;
  private final Counter mCounter = new Counter();

  /** Construct the sequence. */
  public A002976() {
    super(4);
  }

  /**
   * Return the four counts in the order:
   * 00, 01, 10, 11.
   * The indices describe the left and right boundary types.
   * @return counts
   */
  protected Z[] nextCounts() {
    return mCounter.compute(++mK);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z v : nextCounts()) {
      sum = sum.add(v);
    }
    return sum;
  }

  private static class Counter {
    private int mK;
    private int mOffset;
    private int mMaxX;
    private int mMinY;
    private int mMaxY;
    private int mPendingXReturn;

    private int[] mTraceX;
    private int[] mTraceY;

    private int[] mLow;
    private int[] mHigh;
    private boolean[] mVerticalEdge;

    private boolean[] mHorizontalEdge;
    private boolean[][] mField;

    private Z[][] mCount;

    private boolean mSplitActive;
    private int mSplitX;
    private int mSplitY;
    private boolean mSplitH;
    private boolean mSplitL;

    private static final int[][] DELTAS = {
      {1, 0}, {0, 1}, {-1, 0}, {0, -1}
    };

    Z[] compute(final int k) {
      mK = k;
      mOffset = k + 1;
      mTraceX = new int[k + 1];
      mTraceY = new int[k + 1];
      mLow = new int[k + 1];
      mHigh = new int[k + 1];
      mVerticalEdge = new boolean[k + 1];
      mHorizontalEdge = new boolean[2 * k + 3];
      mField = new boolean[k + 1][2 * k + 3];
      mCount = new Z[2][2];
      for (int i = 0; i < 2; ++i) {
        for (int j = 0; j < 2; ++j) {
          mCount[i][j] = Z.ZERO;
        }
      }
      mMaxX = 0;
      mMinY = 0;
      mMaxY = 0;
      mPendingXReturn = k + 1;
      for (int x = 0; x <= k; ++x) {
        mLow[x] = k + 1;
        mHigh[x] = -k - 1;
      }
      mLow[0] = 0;
      mHigh[0] = 0;
      mHorizontalEdge[mOffset] = true;
      mField[0][mOffset] = true;
      mSplitActive = false;
      solve(0, false);
      // Symmetry of the problem.
      assert mCount[0][1].equals(mCount[1][0]);
      return new Z[] {mCount[0][0], mCount[0][1], mCount[1][0], mCount[1][1]
      };
    }

    private void solve(final int lvl, final boolean hadVertical) {
      final int xpos = mTraceX[lvl];
      final int ypos = mTraceY[lvl];
      // Must eventually reach maximum x.
      if (xpos + (mK - lvl) < mMaxX) {
        return;
      }
      // Horizontal minimality and irreducibility.
      int xbt = xpos;
      int vEdgesMissing = 0;
      for (int x = xpos - 1; x >= 0; --x) {
        if (!mVerticalEdge[x]) {
          xbt = x;
          ++vEdgesMissing;
        }
      }
      if (mPendingXReturn < xbt) {
        xbt = mPendingXReturn;
        if (vEdgesMissing == 0) {
          vEdgesMissing = 1;
        }
      }
      if (mSplitActive && mSplitX < xbt) {
        xbt = mSplitX;
        if (vEdgesMissing == 0) {
          vEdgesMissing = 1;
        }
      }
      final int mindistX;
      if (xbt < xpos) {
        mindistX = xpos + mMaxX - 2 * xbt;
      } else {
        mindistX = mMaxX - xpos;
      }
      // Vertical minimality.
      int ybtH = ypos;
      int ybtL = ypos;
      int hEdgesMissing = 0;
      for (int y = ypos - 1; y >= mMinY; --y) {
        if (!mHorizontalEdge[y + mOffset]) {
          ybtL = y;
          ++hEdgesMissing;
        }
      }
      for (int y = ypos; y <= mMaxY; ++y) {
        if (!mHorizontalEdge[y + mOffset]) {
          ybtH = y;
          ++hEdgesMissing;
        }
      }
      final int mindistY = (ybtH - ybtL) + Math.min(ybtH - ypos, ypos - ybtL);
      if (mK - lvl < Math.max(mindistX, hEdgesMissing - 1) + Math.max(mindistY, vEdgesMissing)) {
        return;
      }
      if (lvl == mK) {
        // Leaf node.
        final int xK = mTraceX[mK];
        final int yK = mTraceY[mK];
        final boolean lpos = mHigh[0] > 0;
        final boolean lneg = mLow[0] < 0;
        final boolean rpos = mHigh[xK] > yK;
        final boolean rneg = mLow[xK] < yK;
        if ((lpos || lneg) && (rpos || rneg)) {
          if (mSplitActive && (mSplitX != xK || mSplitY != yK)) {
            return;
          }
          final int left = lpos && lneg ? 1 : 0;
          final int right = rpos && rneg ? 1 : 0;
          mCount[left][right] = mCount[left][right].add(Z.ONE);
        }
        return;
      }
      // Branch node.
      for (final int[] delta : DELTAS) {
        final int dx = delta[0];
        final int dy = delta[1];
        final int x = xpos + dx;
        final int y = ypos + dy;
        if (x < 0 || (!hadVertical && dy < 0)) {
          continue;
        }
        final int yi = y + mOffset;
        if (mField[x][yi]) {
          continue;
        }
        // Save state for backtracking.
        final int oldMaxX = mMaxX;
        final int oldMinY = mMinY;
        final int oldMaxY = mMaxY;
        final int oldPending = mPendingXReturn;
        final int oldLow = mLow[x];
        final int oldHigh = mHigh[x];
        final boolean oldVertical = mVerticalEdge[x];
        final boolean oldHorizontal = mHorizontalEdge[yi];
        final boolean oldSplitActive = mSplitActive;
        final int oldSplitX = mSplitX;
        final int oldSplitY = mSplitY;
        final boolean oldSplitH = mSplitH;
        final boolean oldSplitL = mSplitL;
        mField[x][yi] = true;
        if (x > mMaxX) {
          if (mPendingXReturn == mK + 1) {
            mPendingXReturn = mMaxX;
          }
          mMaxX = x;
        }
        if (x <= mPendingXReturn) {
          mPendingXReturn = mK + 1;
        }
        if (y > mMaxY) {
          mMaxY = y;
        } else if (y < mMinY) {
          mMinY = y;
        }
        mTraceX[lvl + 1] = x;
        mTraceY[lvl + 1] = y;
        mLow[x] = Math.min(oldLow, y);
        mHigh[x] = Math.max(oldHigh, y);
        mVerticalEdge[x] = oldVertical || dy != 0;
        mHorizontalEdge[yi] = oldHorizontal || dx != 0;
        if (mSplitActive) {
          if (x < mSplitX) {
            mSplitActive = false;
          } else if (x == mSplitX) {
            if (y > mSplitY && mSplitH) {
              mSplitActive = false;
            }
            if (y < mSplitY && mSplitL) {
              mSplitActive = false;
            }
          }
        } else if (x == mMaxX) {
          mSplitActive = true;
          mSplitX = x;
          mSplitY = y;
          mSplitH = mHigh[x] > mSplitY;
          mSplitL = mLow[x] < mSplitY;
        }
        solve(lvl + 1, hadVertical || dy != 0);
        // Restore state.
        mSplitActive = oldSplitActive;
        mSplitX = oldSplitX;
        mSplitY = oldSplitY;
        mSplitH = oldSplitH;
        mSplitL = oldSplitL;
        mMaxX = oldMaxX;
        mMinY = oldMinY;
        mMaxY = oldMaxY;
        mPendingXReturn = oldPending;
        mField[x][yi] = false;
        mLow[x] = oldLow;
        mHigh[x] = oldHigh;
        mVerticalEdge[x] = oldVertical;
        mHorizontalEdge[yi] = oldHorizontal;
      }
    }
  }
}
