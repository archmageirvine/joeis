package irvine.math.lattice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/**
 * Persistent birth with exactly one live neighbor on the f.c.c. lattice,
 * starting at the origin and identifying signed permutations of coordinates.
 * @author Gregory Morse
 */
public final class FccOrbitGrowth {

  private static final Lattice LATTICE = Lattices.FCC;

  private static final class Shell {
    private final BitSet mSeen = new BitSet();
    private final BitSet mPending = new BitSet();
  }

  private final List<Shell> mShells = new ArrayList<>();
  private final long[] mNeighbors = new long[LATTICE.neighbourCount(LATTICE.origin())];
  private long[] mFrontier = {LATTICE.origin()};
  private long[] mNext = new long[16];
  private int mSize = 1;
  private int mCandidates;
  private long mPlaneBirths = 1;

  /** Construct the initial generation. */
  public FccOrbitGrowth() {
    mShells.add(new Shell());
    mShells.get(0).mSeen.set(0);
  }

  private static int coordinate(final long p, final int k) {
    return Math.toIntExact(LATTICE.ordinate(p, k));
  }

  private static long canonical(final long p) {
    final int a = Math.abs(coordinate(p, 0));
    final int b = Math.abs(coordinate(p, 1));
    final int c = Math.abs(coordinate(p, 2));
    final int high = Math.max(a, Math.max(b, c));
    final int low = Math.min(a, Math.min(b, c));
    return LATTICE.toPoint(high, a + b + c - high - low, low);
  }

  private static int orbitSize(final long p) {
    final int x = coordinate(p, 0);
    final int y = coordinate(p, 1);
    final int z = coordinate(p, 2);
    final int orders = x == y && y == z ? 1 : x == y || y == z ? 3 : 6;
    return orders << ((x != 0 ? 1 : 0) + (y != 0 ? 1 : 0) + (z != 0 ? 1 : 0));
  }

  private static int index(final long p) {
    final long y = LATTICE.ordinate(p, 1);
    return Math.toIntExact(y * (y + 1) / 2 + LATTICE.ordinate(p, 2));
  }

  private void touch(final long p, final int multiplicity) {
    final int x = coordinate(p, 0);
    final int index = index(p);
    while (mShells.size() <= x) {
      mShells.add(new Shell());
    }
    final Shell shell = mShells.get(x);
    if (shell.mSeen.get(index)) {
      shell.mPending.clear(index);
    } else {
      shell.mSeen.set(index);
      if (multiplicity == 1) {
        shell.mPending.set(index);
        if (mCandidates == mNext.length) {
          mNext = Arrays.copyOf(mNext, Math.multiplyExact(2, mCandidates));
        }
        mNext[mCandidates++] = p;
      }
    }
  }

  private void spread(final long p) {
    for (int j = 0; j < mNeighbors.length; ++j) {
      mNeighbors[j] = canonical(LATTICE.neighbour(p, j));
    }
    final int from = orbitSize(p);
    // Double count edges: |P| times the number of Q neighbors of a
    // representative of P equals |Q| times the reverse count.
    for (int j = 0; j < mNeighbors.length; ++j) {
      final long q = mNeighbors[j];
      final int to = orbitSize(q);
      if (from % to == 0) {
        touch(q, from / to);
      } else {
        // A nonintegral per-edge weight requires grouping the neighbors.
        int first = 0;
        while (mNeighbors[first] != q) {
          ++first;
        }
        if (first == j) {
          int copies = 1;
          for (int k = j + 1; k < mNeighbors.length; ++k) {
            if (mNeighbors[k] == q) {
              ++copies;
            }
          }
          touch(q, from * copies / to);
        }
      }
    }
  }

  /** Advance the state by one generation. */
  public void advance() {
    mCandidates = 0;
    for (int k = 0; k < mSize; ++k) {
      spread(mFrontier[k]);
    }
    mSize = 0;
    mPlaneBirths = 0;
    for (int k = 0; k < mCandidates; ++k) {
      final long p = mNext[k];
      final BitSet pending = mShells.get(coordinate(p, 0)).mPending;
      final int index = index(p);
      if (pending.get(index)) {
        pending.clear(index);
        mNext[mSize++] = p;
        if (coordinate(p, 2) == 0) {
          // Each zero coordinate occupies any given axis equally often.
          mPlaneBirths += orbitSize(p) * (coordinate(p, 1) == 0 ? 2 : 1) / 3;
        }
      }
    }
    final long[] tmp = mFrontier;
    mFrontier = mNext;
    mNext = tmp;
  }

  /**
   * Return the number of births in the plane z=0 at the current stage.
   * @return the number of births
   */
  public long planeBirths() {
    return mPlaneBirths;
  }
}
