package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355903 Variant of Stepping Stones problem: here the stone you place only needs to divide the sum of its 8 neighbors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A355903 extends LambdaSequence {

  private static final class Board {
    private static final int WIDTH = 256;
    private static final int OCCUPIED = 8 * WIDTH; // Larger than any sum of eight neighbours.
    private static final int[] STEP = {-WIDTH - 1, -WIDTH, -WIDTH + 1, 1, WIDTH + 1, WIDTH, WIDTH - 1, -1};
    private final int[] mSum = new int[WIDTH * WIDTH];
    private final boolean[] mOccupied = new boolean[WIDTH * WIDTH];
    private final int[] mAdjacent = new int[WIDTH * WIDTH];
    private final int[] mFrontier = new int[8 * WIDTH];
    private int mSize;
    private int mBest = 1;

    private void put(final int cell, final int k) {
      mOccupied[cell] = true;
      for (final int delta : STEP) {
        final int p = cell + delta;
        if (mSum[p] == 0) {
          mFrontier[mSize++] = p;
        }
        mSum[p] += k;
        if (k > 1) {
          ++mAdjacent[p];
        }
      }
    }

    private void remove(final int cell, final int k) {
      mOccupied[cell] = false;
      for (final int delta : STEP) {
        final int p = cell + delta;
        mSum[p] -= k;
        if (mSum[p] == 0) {
          --mSize;
        }
        if (k > 1) {
          --mAdjacent[p];
        }
      }
    }

    // Identify rotations and reflections around the first numbered stone.
    private boolean canonical(final int cell) {
      int mask = 0;
      for (int j = 0; j < STEP.length; ++j) {
        if (mOccupied[cell + STEP[j]]) {
          mask |= 1 << j;
        }
      }
      for (int start = 0; start < STEP.length; start += 2) {
        for (int dir = -1; dir <= 1; dir += 2) {
          int image = 0;
          for (int j = 0; j < STEP.length; ++j) {
            if (mOccupied[cell + STEP[(start + dir * j) & 7]]) {
              image |= 1 << j;
            }
          }
          if (image < mask) {
            return false;
          }
        }
      }
      return true;
    }

    // Defer each initial stone until it first contributes to a move. Its
    // site must not touch any earlier numbered stone, or their sums change.
    private void place(final int cell, final int k, final int ones, final int need, final int start) {
      if (need == 0) {
        if (k == 2 && !canonical(cell)) {
          return;
        }
        put(cell, k);
        search(k + 1, ones);
        remove(cell, k);
      } else {
        for (int j = start; j <= STEP.length - need; ++j) {
          final int p = cell + STEP[j];
          if (!mOccupied[p] && mAdjacent[p] == 0) {
            put(p, 1);
            place(cell, k, ones - 1, need - 1, j + 1);
            remove(p, 1);
          }
        }
      }
    }

    // Without any spare unit stones, only frontier cells with two or more
    // neighbours can carry a future stone. Keep occupied cells out of the
    // search by marking them with a large negative offset.
    private void finish(final int k) {
      if (k + 6 >= WIDTH / 2) {
        throw new UnsupportedOperationException("Increase board size");
      }
      mBest = Math.max(mBest, k - 1);
      final int size = mSize;
      for (int j = 0; j < size; ++j) {
        final int cell = mFrontier[j];
        final int s = mSum[cell];
        if (s >= k && s % k == 0) {
          mSum[cell] -= OCCUPIED;
          for (final int delta : STEP) {
            final int p = cell + delta;
            if (mSum[p] == 0) {
              mFrontier[mSize++] = p;
            }
            mSum[p] += k;
          }
          finish(k + 1);
          mSize = size;
          for (final int delta : STEP) {
            mSum[cell + delta] -= k;
          }
          mSum[cell] += OCCUPIED;
        }
      }
    }

    private void search(final int k, final int ones) {
      if (ones == 0) {
        for (int i = 0; i < mSize; ++i) {
          if (mOccupied[mFrontier[i]]) {
            mSum[mFrontier[i]] -= OCCUPIED;
          }
        }
        finish(k);
        for (int i = 0; i < mSize; ++i) {
          if (mOccupied[mFrontier[i]]) {
            mSum[mFrontier[i]] += OCCUPIED;
          }
        }
        return;
      }
      if (k + 6 >= WIDTH / 2) {
        throw new UnsupportedOperationException("Increase board size");
      }
      mBest = Math.max(mBest, k - 1);
      // At most two ones remain after the first move. Thus all subsequent
      // moves have a previously placed neighbour and lie on the frontier.
      for (int j = 0; j < mSize; ++j) {
        final int p = mFrontier[j];
        if (!mOccupied[p] && mSum[p] + ones >= k) {
          final int spare = (mSum[p] + ones) % k;
          if (spare <= ones) {
            place(p, k, ones, ones - spare, 0);
          }
        }
      }
    }

    private Z solve(final int n) {
      for (int count = 2; count <= n; count += 2) {
        place(WIDTH * WIDTH / 2 + WIDTH / 2, 2, n, count, 0);
      }
      return Z.valueOf(mBest);
    }
  }

  /**
   * Run the exhaustive search, including for the slow fourth term.
   * @param n number of initial stones
   * @return largest playable stone
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Board().solve((int) n);
  }

  /** Construct the sequence. */
  public A355903() {
    // The full search for four initial stones takes about eight minutes.
    super(1, n -> n == 4 ? Z.valueOf(67) : compute(n));
  }
}
