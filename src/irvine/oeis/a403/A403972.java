package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403972: Number of directed Hamiltonian paths on an n X n grid,
 * @author Sean A. Irvine
 */
public class A403972 extends Sequence1 {

  private int mN = 0;

  private int[][] mAdj;
  private boolean[] mVisited;
  private int[] mStack;
  private int mSize;

  /**
   * Construct the graph.
   */
  private void buildGraph() {
    final int v = mN * mN;
    mAdj = new int[v][];
    mSize = v;

    final int[] dx = {-3, 3, 0, 0, -2, -2, 2, 2};
    final int[] dy = {0, 0, -3, 3, -2, 2, -2, 2};

    for (int y = 0; y < mN; ++y) {
      for (int x = 0; x < mN; ++x) {
        final int[] tmp = new int[8];
        int cnt = 0;
        for (int d = 0; d < 8; ++d) {
          final int xx = x + dx[d];
          final int yy = y + dy[d];
          if (xx >= 0 && xx < mN && yy >= 0 && yy < mN) {
            tmp[cnt++] = yy * mN + xx;
          }
        }
        mAdj[y * mN + x] = new int[cnt];
        System.arraycopy(tmp, 0, mAdj[y * mN + x], 0, cnt);
      }
    }

    mVisited = new boolean[v];
    mStack = new int[v];
  }

  /**
   * Find the smallest vertex index in the D4 orbit of (x,y).
   * @param x x coordinate
   * @param y y coordinate
   * @return canonical vertex index
   */
  private int canonical(final int x, final int y) {
    final int a = mN - 1;
    final int[] xx = {x, y, a - x, a - y, a - x, y, x, a - y};
    final int[] yy = {y, a - x, a - y, x, a - y, a - x, y, x};

    int min = mSize;
    for (int k = 0; k < 8; ++k) {
      min = Math.min(min, yy[k] * mN + xx[k]);
    }
    return min;
  }

  /**
   * Size of the D4 orbit of a vertex.
   * @param x x coordinate
   * @param y y coordinate
   * @return orbit size
   */
  private int orbitSize(final int x, final int y) {
    final int a = mN - 1;
    final int[] xx = {x, y, a - x, a - y, a - x, y, x, a - y};
    final int[] yy = {y, a - x, a - y, x, a - y, a - x, y, x};

    final boolean[] seen = new boolean[mSize];
    int cnt = 0;
    for (int k = 0; k < 8; ++k) {
      final int v = yy[k] * mN + xx[k];
      if (!seen[v]) {
        seen[v] = true;
        ++cnt;
      }
    }
    return cnt;
  }

  /**
   * Test whether the current vertex and all unvisited vertices induce a connected graph.
   * @param current current vertex
   * @param remaining number of unvisited vertices
   * @return true if connected
   */
  private boolean connected(final int current, final int remaining) {
    if (remaining == 0) {
      return true;
    }

    final boolean[] seen = new boolean[mSize];
    int top = 0;
    int count = 0;

    mStack[top++] = current;
    seen[current] = true;

    while (top > 0) {
      final int v = mStack[--top];
      ++count;

      for (final int w : mAdj[v]) {
        if (!mVisited[w] && !seen[w]) {
          seen[w] = true;
          mStack[top++] = w;
        }
      }
    }

    return count == remaining + 1;
  }

  /**
   * Count Hamiltonian paths starting at the given vertex.
   * @param v current vertex
   * @param remaining number of vertices still to visit
   * @return number of completions
   */
  private Z search(final int v, final int remaining) {
    if (remaining == 0) {
      return Z.ONE;
    }

    if (!connected(v, remaining)) {
      return Z.ZERO;
    }

    Z count = Z.ZERO;

    for (final int w : mAdj[v]) {
      if (!mVisited[w]) {
        mVisited[w] = true;
        count = count.add(search(w, remaining - 1));
        mVisited[w] = false;
      }
    }

    return count;
  }

  @Override
  public Z next() {
    ++mN;
    buildGraph();
    Z total = Z.ZERO;
    for (int y = 0; y < mN; ++y) {
      for (int x = 0; x < mN; ++x) {
        final int start = y * mN + x;
        // Only search one vertex from each D4 orbit.
        if (canonical(x, y) == start) {
          mVisited[start] = true;
          final Z paths = search(start, mSize - 1);
          mVisited[start] = false;
          total = total.add(paths.multiply(orbitSize(x, y)));
        }
      }
    }
    return total;
  }
}
