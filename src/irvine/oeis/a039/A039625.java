package irvine.oeis.a039;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A039625 Number of planar simply-connected mono-q-polyhexes for q=5.
 * @author Gregory Morse
 */
public class A039625 extends Sequence1 {

  // Ring r about the q-gon has q sectors of r hexagons each.
  // Keep the six neighbours in cyclic order, including repeated
  // neighbours at the seam of a two-sector cone.
  static final class Census {
    private final int mQ;
    private final boolean mTrees;
    private final int[][] mNeighbours;
    private final int[][] mImages;
    private final int[] mCells;
    private final int[] mBoundary;
    private final boolean[] mSeen;
    private final boolean[] mOccupied;
    private Z mCount = Z.ZERO;
    private Z mFixed = Z.ZERO;

    private int cell(final int r, final int i) {
      return r == 0 ? 0 : 1 + mQ * r * (r - 1) / 2 + Math.floorMod(i, mQ * r);
    }

    private void ring(final int r) {
      for (int i = 0; i < mQ * r; ++i) {
        final int k = cell(r, i);
        final int s = i / r;
        final boolean corner = i % r == 0;
        mNeighbours[k] = new int[] {
          cell(r, i - 1),
          cell(r + 1, i + s - (corner ? 1 : 0)),
          cell(r + 1, i + s + (corner ? 0 : 1)),
          corner ? cell(r + 1, i + s + 1) : cell(r, i + 1),
          corner ? cell(r, i + 1) : cell(r - 1, i - s),
          cell(r - 1, i - s - (corner ? 0 : 1))
        };
        for (int j = 0; j < mImages.length; ++j) {
          mImages[j][k] = cell(r, (j / 2) * r + ((j & 1) == 0 ? -i : i));
        }
      }
    }

    Census(final int n, final int q, final boolean trees) {
      mQ = q;
      mTrees = trees;
      final int size = cell(n + 1, 0);
      mCells = new int[n];
      mBoundary = new int[size];
      mSeen = new boolean[size];
      mOccupied = new boolean[size];
      mNeighbours = new int[size][];
      mImages = new int[trees ? 1 : 2 * q][size];
      for (int r = 1; r < n; ++r) {
        ring(r);
      }
      mOccupied[0] = true;
      mSeen[0] = true;
      for (int i = 0; i < q; ++i) {
        mSeen[i + 1] = true;
        mBoundary[i] = i + 1;
      }
      // A tree at a digon or triangle has a single attachment.
      // Anchor it at site 1, leaving just the reflection in its axis.
      search(1, 0, trees ? 1 : q, 1);
    }

    private boolean fixed(final int[] image) {
      for (final int k : mCells) {
        if (!mOccupied[image[k]]) {
          return false;
        }
      }
      return true;
    }

    private void search(final int used, final int start, final int end, final int euler) {
      if (used == mCells.length) {
        if (euler == 1) {
          mCount = mCount.add(1);
          for (final int[] image : mImages) {
            if (fixed(image)) {
              mFixed = mFixed.add(1);
            }
          }
        }
        return;
      }
      for (int i = start; i < end; ++i) {
        final int k = mBoundary[i];
        final int[] neighbours = mNeighbours[k];
        int edges = 0;
        int corners = 0;
        for (int j = 0; j < neighbours.length; ++j) {
          if (mOccupied[neighbours[j]]) {
            ++edges;
            if (mOccupied[neighbours[(j + 1) % neighbours.length]]) {
              ++corners;
            }
          }
        }
        if (!mTrees || edges == 1) {
          mCells[used] = k;
          mOccupied[k] = true;
          int top = end;
          for (final int x : neighbours) {
            if (!mSeen[x]) {
              mSeen[x] = true;
              mBoundary[top++] = x;
            }
          }
          // Euler characteristic of the dual complex: cells minus
          // adjacencies plus triples meeting at a vertex.
          search(used + 1, i + 1, top, euler + 1 - edges + corners);
          while (top > end) {
            mSeen[mBoundary[--top]] = false;
          }
          mOccupied[k] = false;
        }
      }
    }

    Z count() {
      return mCount;
    }

    Z fixed() {
      return mFixed;
    }
  }

  private final int mQ;
  private int mN = 0;

  protected A039625(final int q) {
    mQ = q;
  }

  /** Construct the sequence. */
  public A039625() {
    this(5);
  }

  @Override
  public Z next() {
    // Burnside over all rotations and reflections about the q-gon.
    return new Census(++mN, mQ, false).fixed().divide(2L * mQ);
  }
}
