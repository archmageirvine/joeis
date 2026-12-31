package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402985 Number of n-building skylines where each building has height h from which it sees exactly h other buildings in total to its left and right.
 * @author Roman Anishchenko
 */
public class A402985 extends Sequence0 {

  private final boolean mSymmetric;
  private int mN = -1;
  private long mCount;

  private int[] mSeq;
  private int[] mRemVis;
  private int[] mMaxP;
  private int[] mMaxQ;

  private int[][] mNeed;
  private int[][] mUBBuf;
  private int[][] mLBBuf;
  private int[][] mSavedRemBuf;
  private int[][] mActiveIBuf;
  private int[][] mModIdxBuf;
  private int[][] mOldPBuf;
  private int[][] mOldQBuf;
  private int[][] mNextJZBuf;

  /** Construct the sequence. */
  public A402985() {
    this(false);
  }

  /**
   * Choose whether to count all skylines or only symmetric ones.
   * @param symmetric true to restrict to palindromic skylines
   */
  protected A402985(final boolean symmetric) {
    mSymmetric = symmetric;
  }

  private static int floorStrictLt(final int p, final int d, final int q) {
    return (int) Math.floorDiv((long) p * d - 1, q);
  }

  private static int ceilGe(final int p, final int d, final int q) {
    return (int) -Math.floorDiv(-((long) p * d), q);
  }

  private long solve(final int n) {
    mCount = 0;
    mSeq = new int[n];
    mRemVis = new int[n];
    mMaxP = new int[n];
    mMaxQ = new int[n];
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
    return mCount;
  }

  private void dfs(final int m, final int[] parentUB, final int[] justZero, final int jzCount) {
    final int n = mSeq.length;
    if (m == n) {
      for (int i = 0; i < n; ++i) {
        if (mRemVis[i] != 0) {
          return;
        }
      }
      ++mCount;
      return;
    }

    // m-1 always sees m.
    if (m > 0 && mRemVis[m - 1] == 0) {
      return;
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
      return;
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
            return;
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
            return;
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
          return;
        }
        if (canCount == req) {
          for (int j = m; j < n; ++j) {
            final int nd = mNeed[idx][j];
            if (nd <= ub[j] && nd > lb[j]) {
              lb[j] = nd;
              if (lb[j] > ub[j]) {
                return;
              }
              changed = true;
            }
          }
        }
      }
    }

    // Enforce palindrome symmetry bounds before tightening the current vertex.
    if (mSymmetric) {
      final int mirror = n - 1 - m;
      if (m < mirror) {
        final int lo = Math.max(lb[m], lb[mirror]);
        final int hi = Math.min(ub[m], ub[mirror]);
        if (lo > hi) {
          return;
        }
        lb[m] = lo;
        ub[m] = hi;
        lb[mirror] = lo;
        ub[mirror] = hi;
      } else if (m > mirror) {
        final int forced = mSeq[mirror];
        if (forced < lb[m] || forced > ub[m]) {
          return;
        }
        lb[m] = forced;
        ub[m] = forced;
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
        return;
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
      return;
    }
    if (sumUB < remSum + 2 * (n - 1 - m)) {
      return;
    }
    if (sumLB == sumUB && ((sumUB - remSum) & 1) != 0) {
      return;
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
          dfs(m + 1, ub, nextJZ, nextJZCount);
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
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    return Z.valueOf(solve(mN));
  }
}
