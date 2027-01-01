package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Point;

/**
 * A403168 No-3-in-line problem up to real affine equivalence: number of Aff(R^2)-inequivalent ways of placing 2*n points on an n X n grid so that no three are in a line.
 * @author Sean A. Irvine
 */
public class A403168 extends Sequence0 {

  // After Jacob Davies

  /** Pair of rational coordinates. */
  private static class RP implements Comparable<RP> {
    final Q mX;
    final Q mY;

    RP(final Q x, final Q y) {
      mX = x;
      mY = y;
    }

    @Override
    public int compareTo(final RP other) {
      final int c = mX.compareTo(other.mX);
      return c != 0 ? c : mY.compareTo(other.mY);
    }

    @Override
    public String toString() {
      return mX + "," + mY;
    }
  }

  private int mN;
  private int mM;
  private Point[] mPoints;
  private BitSet[][] mLine;
  private int[] mChosen;
  private Map<String, int[]> mD4;

  private void buildLines() {
    mLine = new BitSet[mM][mM];
    for (int i = 0; i < mM; ++i) {
      final Point a = mPoints[i];
      for (int j = i + 1; j < mM; ++j) {
        final Point b = mPoints[j];
        final BitSet line = new BitSet(mM);
        for (int k = 0; k < mM; ++k) {
          final Point p = mPoints[k];
          if ((long) (p.left() - a.left()) * (b.right() - a.right()) == (long) (p.right() - a.right()) * (b.left() - a.left())) {
            line.set(k);
          }
        }
        mLine[i][j] = line;
        mLine[j][i] = line;
      }
    }
  }

  /** Canonical D4 representation of a selected configuration. */
  private String d4Key() {
    String best = null;
    for (int fx = 0; fx < 2; ++fx) {
      for (int fy = 0; fy < 2; ++fy) {
        for (int tr = 0; tr < 2; ++tr) {
          final int[][] a = new int[2 * mN][2];
          for (int i = 0; i < 2 * mN; ++i) {
            final Point p = mPoints[mChosen[i]];
            final int x = fx == 0 ? p.left() : mN - 1 - p.left();
            final int y = fy == 0 ? p.right() : mN - 1 - p.right();
            a[i][0] = tr == 0 ? x : y;
            a[i][1] = tr == 0 ? y : x;
          }
          Arrays.sort(a, Comparator.comparingInt((int[] u) -> u[0]).thenComparingInt(u -> u[1]));
          final StringBuilder sb = new StringBuilder();
          for (int[] p : a) {
            sb.append(p[0]).append(',').append(p[1]).append(';');
          }
          final String key = sb.toString();
          if (best == null || key.compareTo(best) < 0) {
            best = key;
          }
        }
      }
    }
    return best;
  }

  /** Enumerate all affine coordinate systems and find the least one. */
  private String affineKey(final int[] selected) {
    final int len = selected.length;
    final Point[] s = new Point[len];
    for (int i = 0; i < len; ++i) {
      s[i] = mPoints[selected[i]];
    }

    String best = null;
    for (int i = 0; i < len; ++i) {
      final Point p0 = s[i];
      for (int j = 0; j < len; ++j) {
        final Point p1 = s[j];
        final long ux = p1.left() - p0.left();
        final long uy = p1.right() - p0.right();
        for (int k = 0; k < len; ++k) {
          final Point p2 = s[k];
          final long vx = p2.left() - p0.left();
          final long vy = p2.right() - p0.right();
          final long d = ux * vy - uy * vx;
          if (d == 0) {
            continue;
          }
          final List<RP> coords = new ArrayList<>(len);
          for (final Point p : s) {
            final long dx = p.left() - p0.left();
            final long dy = p.right() - p0.right();
            coords.add(new RP(new Q(dx * vy - dy * vx, d), new Q(ux * dy - uy * dx, d)));
          }
          coords.sort(null);
          final StringBuilder sb = new StringBuilder();
          for (RP q : coords) {
            sb.append(q).append(';');
          }
          final String key = sb.toString();
          if (best == null || key.compareTo(best) < 0) {
            best = key;
          }
        }
      }
    }

    return best;
  }

  private void record() {
    final String key = d4Key();
    if (!mD4.containsKey(key)) {
      mD4.put(key, mChosen.clone());
    }
  }

  private void dfs(final int r, final int count, final BitSet blocked, final int[] colCnt) {
    if (r == mN) {
      record();
      return;
    }

    final int start = r * mN;
    final List<Integer> row = new ArrayList<>();
    for (int c = 0; c < mN; ++c) {
      final int u = start + c;
      if (colCnt[c] < 2 && !blocked.get(u)) {
        row.add(u);
      }
    }
    for (int i = 0; i < row.size(); ++i) {
      final int u = row.get(i);
      // Symmetry-breaking condition
      if (r == 0 && u % mN > (mN - 1) / 2) {
        break;
      }
      final BitSet bu = (BitSet) blocked.clone();
      for (int j = 0; j < count; ++j) {
        bu.or(mLine[u][mChosen[j]]);
      }
      for (int j = i + 1; j < row.size(); ++j) {
        final int v = row.get(j);
        if (bu.get(v)) {
          continue;
        }
        final BitSet bv = (BitSet) bu.clone();
        bv.or(mLine[u][v]);
        for (int k = 0; k < count; ++k) {
          bv.or(mLine[v][mChosen[k]]);
        }
        final int cu = u % mN;
        final int cv = v % mN;
        ++colCnt[cu];
        ++colCnt[cv];
        mChosen[count] = u;
        mChosen[count + 1] = v;
        dfs(r + 1, count + 2, bv, colCnt);
        --colCnt[cu];
        --colCnt[cv];
      }
    }
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    mM = mN * mN;
    mPoints = new Point[mM];
    for (int x = 0; x < mN; ++x) {
      for (int y = 0; y < mN; ++y) {
        mPoints[x * mN + y] = new Point(x, y);
      }
    }
    buildLines();

    mChosen = new int[2 * mN];
    mD4 = new HashMap<>();
    dfs(0, 0, new BitSet(mM), new int[mN]);
    final Set<String> affine = new HashSet<>();
    for (int[] selected : mD4.values()) {
      final String key = affineKey(selected);
      if (key != null) {
        affine.add(key);
      }
    }
    return Z.valueOf(affine.size());
  }
}
