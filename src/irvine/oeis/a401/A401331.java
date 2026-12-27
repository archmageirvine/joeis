package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401331 Number of n-step self-avoiding walks on the square lattice that start with a step down and in which each later step either continues straight or turns 90 degrees counterclockwise.
 * @author Sean A. Irvine
 */
public class A401331 extends Sequence1 {

  private static final int[] DX = {0, 1, 0, -1};
  private static final int[] DY = {-1, 0, 1, 0};

  private int mN = 0;
  private Z mCount;

  private void search(final int x, final int y, final int dir, final int depth, final boolean[][] visited) {
    if (depth == mN) {
      mCount = mCount.add(Z.ONE);
      return;
    }
    for (int turn = 0; turn <= 1; ++turn) {
      final int d = (dir + turn) & 3;
      final int nx = x + DX[d];
      final int ny = y + DY[d];
      if (!visited[nx][ny]) {
        visited[nx][ny] = true;
        search(nx, ny, d, depth + 1, visited);
        visited[nx][ny] = false;
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    // The walk cannot extend beyond these coordinates.
    final int size = 2 * mN + 1;
    final boolean[][] visited = new boolean[size][size];
    final int x = mN;
    final int y = mN;
    visited[x][y] = true;
    // First step is downward
    visited[x][y - 1] = true;
    mCount = Z.ZERO;
    if (mN == 1) {
      return Z.ONE;
    }
    search(x, y - 1, 0, 1, visited);
    return mCount;
  }
}
