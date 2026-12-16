package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402788 Triangle read by rows: row n is the lexicographically earliest n-building skyline such that each building of height h sees exactly h other buildings in total to its left and right.
 * @author Sean A. Irvine
 */
public class A402788 extends Sequence1 {

  // After Roman Anishchenko C++
  // https://github.com/roman-oeis/a402788/tree/main/scripts

  private int mN = 0;
  private int[] mRow = null;
  private int mPos = 0;

  private int[] mSeq;
  private int[] mRemVis;
  private int[] mMaxP;
  private int[] mMaxQ;
  private int[] mAnswer;

  private int[][] mNeed;
  private int[][] mUBBuf;
  private int[][] mLBBuf;
  private int[][] mSavedRemBuf;
  private int[][] mActiveIBuf;
  private int[][] mModIdxBuf;
  private int[][] mOldPBuf;
  private int[][] mOldQBuf;
  private int[][] mNextJZBuf;

  private static int floorStrictLt(final int p, final int d, final int q) {
    return (int) Math.floorDiv((long) p * d - 1, q);
  }

  private static int ceilGe(final int p, final int d, final int q) {
    return (int) -Math.floorDiv(-((long) p * d), q);
  }

  private int solve(final int n) {
    mSeq = new int[n];
    mRemVis = new int[n];
    mMaxP = new int[n];
    mMaxQ = new int[n];
    mAnswer = new int[n];
    mNeed = new int[n][n];
    mUBBuf = new int[n][n];
    mLBBuf = new int[n][n];
    mSavedRemBuf = new int[n][n];
    mActiveIBuf = new int[n][n];
    mModIdxBuf = new int[n][n];
    mOldPBuf = new int[n][n];
    mOldQBuf = new int[n][n];
    mNextJZBuf = new int[n][n];
    dfs(0, null, null, 0);
    return 0;
  }

  private boolean dfs(final int m, final int[] parentUB, final int[] justZero, final int jzCount) {
    final int n = mSeq.length;
    if (m == n) {
      for (int i = 0; i < n; ++i) {
        if (mRemVis[i] != 0) {
          return false;
        }
      }
      System.arraycopy(mSeq, 0, mAnswer, 0, n);
      return true;
    }

    // m-1 always sees m.
    if (m > 0 && mRemVis[m - 1] == 0) {
      return false;
    }
    final int[] ub = mUBBuf[m];
    final int[] lb = mLBBuf[m];
    if (m == 0) {
      for (int j = 0; j < n; ++j) {
        ub[j] = n - 1;
      }
    } else {
      System.arraycopy(parentUB, m, ub, m, n - m);
    }
    for (int j = m; j < n; ++j) {
      if (n == 1) {
        lb[j] = 0;
      } else if (j == 0 || j == n - 1) {
        lb[j] = 1;
      } else {
        lb[j] = 2;
      }
    }
    if (lb[m] > ub[m]) {
      return false;
    }

    // 1. Tighten upper bounds for vertices whose remaining visibility count just reached zero.
    for (int k = 0; k < jzCount; ++k) {
      final int i = justZero[k];
      final int p = mMaxP[i];
      final int q = mMaxQ[i];
      final int base = mSeq[i];
      for (int j = m; j < n; ++j) {
        final int ubJ = base + floorStrictLt(p, j - i, q);
        if (ubJ < ub[j]) {
          ub[j] = ubJ;
          if (ub[j] < lb[j]) {
            return false;
          }
        }
      }
    }

    // 2. Build the need table for active vertices.
    final int[] activeI = mActiveIBuf[m];
    int activeCount = 0;
    int remSum = 0;
    for (int i = 0; i < m; ++i) {
      final int rv = mRemVis[i];
      if (rv > 0) {
        remSum += rv;
        if (i == m - 1) {
          if (rv > n - m) {
            return false;
          }
        } else {
          final int idx = activeCount++;
          activeI[idx] = i;
          final int p = mMaxP[i];
          final int q = mMaxQ[i];
          final int base = mSeq[i];

          for (int j = m; j < n; ++j) {
            final int nd = base + ceilGe(p, j - i, q);
            mNeed[idx][j] = Math.min(nd, n);
          }
        }
      }
    }

    // 3. Fixpoint propagation.
    boolean changed = true;
    while (changed) {
      changed = false;
      for (int idx = 0; idx < activeCount; ++idx) {
        final int i = activeI[idx];
        final int req = mRemVis[i];
        int canCount = 0;
        for (int j = m; j < n; ++j) {
          if (mNeed[idx][j] <= ub[j]) {
            ++canCount;
          }
        }
        if (canCount < req) {
          return false;
        }
        if (canCount == req) {
          for (int j = m; j < n; ++j) {
            final int nd = mNeed[idx][j];
            if (nd <= ub[j] && nd > lb[j]) {
              lb[j] = nd;
              if (lb[j] > ub[j]) {
                return false;
              }
              changed = true;
            }
          }
        }
      }
    }

    // 4. Tighten bounds for the current vertex.
    if (m > 0) {
      int minVisLeft = 1;
      int maxVisLeft = 1;
      for (int idx = 0; idx < activeCount; ++idx) {
        final int nd = mNeed[idx][m];
        if (nd <= lb[m]) {
          ++minVisLeft;
        }
        if (nd <= ub[m]) {
          ++maxVisLeft;
        }
      }
      final int minVisRight = m < n - 1 ? 1 : 0;
      final int maxVisRight = n - 1 - m;
      lb[m] = Math.max(lb[m], minVisLeft + minVisRight);
      ub[m] = Math.min(ub[m], maxVisLeft + maxVisRight);
      if (lb[m] > ub[m]) {
        return false;
      }
    }

    // 5. Edge capacity and parity checks.
    int maxAbsorb = 0;
    int sumUB = 0;
    int sumLB = 0;
    final int m1Active = m > 0 && mRemVis[m - 1] > 0 ? 1 : 0;
    for (int j = m; j < n; ++j) {
      sumUB += ub[j];
      sumLB += lb[j];
      int canSeeJ = m1Active;
      for (int idx = 0; idx < activeCount; ++idx) {
        if (mNeed[idx][j] <= ub[j]) {
          ++canSeeJ;
        }
      }
      int degCap = ub[j] - (j < n - 1 ? 1 : 0);
      degCap = Math.max(0, degCap);
      maxAbsorb += Math.min(canSeeJ, degCap);
    }
    if (remSum > maxAbsorb) {
      return false;
    }
    if (sumUB < remSum + 2 * (n - 1 - m)) {
      return false;
    }
    if (sumLB == sumUB && ((sumUB - remSum) & 1) != 0) {
      return false;
    }

    // 6. Try candidate heights in ascending order.
    final int[] savedRem = mSavedRemBuf[m];
    if (m > 0) {
      System.arraycopy(mRemVis, 0, savedRem, 0, m);
    }
    final int[] modIdx = mModIdxBuf[m];
    final int[] oldP = mOldPBuf[m];
    final int[] oldQ = mOldQBuf[m];
    final int[] nextJZ = mNextJZBuf[m];
    final int minRemM = m < n - 1 ? 1 : 0;
    final int maxRemM = n - 1 - m;
    for (int v = lb[m]; v <= ub[m]; ++v) {
      mSeq[m] = v;
      int visLeft = 0;
      boolean ok = true;
      int modCount = 0;
      int nextJZCount = 0;
      for (int i = 0; i < m; ++i) {
        final int dy = v - mSeq[i];
        final int dx = m - i;
        if (i == m - 1 || (long) dy * mMaxQ[i] >= (long) mMaxP[i] * dx) {
          if (savedRem[i] == 0) {
            ok = false;
            break;
          }
          ++visLeft;
          final int nr = savedRem[i] - 1;
          mRemVis[i] = nr;
          if (nr == 0) {
            nextJZ[nextJZCount++] = i;
          }
          modIdx[modCount] = i;
          oldP[modCount] = mMaxP[i];
          oldQ[modCount] = mMaxQ[i];
          ++modCount;
          mMaxP[i] = dy;
          mMaxQ[i] = dx;
        }
      }
      if (ok) {
        final int remM = v - visLeft;
        if (remM >= minRemM && remM <= maxRemM) {
          mRemVis[m] = remM;
          if (dfs(m + 1, ub, nextJZ, nextJZCount)) {
            return true;
          }
        }
      }

      // Restore modified vertices before trying the next height.
      for (int k = 0; k < modCount; ++k) {
        final int i = modIdx[k];
        mRemVis[i] = savedRem[i];
        mMaxP[i] = oldP[k];
        mMaxQ[i] = oldQ[k];
      }
    }

    return false;
  }

  @Override
  public Z next() {
    if (mRow == null || mPos >= mRow.length) {
      ++mN;
      solve(mN);
      mRow = mAnswer.clone();
      mPos = 0;
    }
    return Z.valueOf(mRow[mPos++]);
  }
}
