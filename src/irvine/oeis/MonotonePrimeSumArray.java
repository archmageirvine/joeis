package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;
import irvine.util.array.DynamicLongArray;

/**
 * Counts rectangles with prime 2 by 2 block sums nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class MonotonePrimeSumArray extends UpperLeftTriangle {

  private static final int CACHED_EDGES = 1 << 20;
  private final int mQ;
  private final int mField;
  private final int[] mRanks;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private final Map<Integer, Transfer> mTransfers = new LinkedHashMap<>(16, 0.75f, true);
  private int mCached = 0;

  /**
   * Define the entry alphabet.
   * @param alphabet number of nonnegative values
   */
  public MonotonePrimeSumArray(final int alphabet) {
    super(1, 2, 2, -1);
    if (alphabet < 2 || alphabet > 4) {
      throw new IllegalArgumentException();
    }
    mQ = alphabet;
    mRanks = new int[4 * (alphabet - 1) + 1];
    Arrays.fill(mRanks, -1);
    int rank = 0;
    for (int s = 2; s < mRanks.length; ++s) {
      if (Z.valueOf(s).isPrime()) {
        mRanks[s] = rank++;
      }
    }
    mField = 1 + Integer.SIZE - Integer.numberOfLeadingZeros(rank - 1);
    hasRAM(true);
  }

  private static final class Move {
    private final int mRow;
    private final long mProfile;

    private Move(final int row, final long profile) {
      mRow = row;
      mProfile = profile;
    }
  }

  private final class Transfer {
    private final int[] mRowStarts;
    private final int[] mEdgeStarts;
    private final long[] mProfiles;
    private final int[] mTargets;
    private final long mGuard;
    private final int mWidth;
    private Z[] mState;
    private int mHeight = 1;

    private Transfer(final int width) {
      mWidth = width;
      final int size = Z.valueOf(mQ).pow(width).intValueExact();
      mRowStarts = new int[size + 1];
      long guard = 0;
      for (int k = 1; k < width; ++k) {
        guard = (guard << mField) | (1L << (mField - 1));
      }
      mGuard = guard;
      final DynamicLongArray profiles = new DynamicLongArray();
      final DynamicIntArray edgeStarts = new DynamicIntArray();
      edgeStarts.set(0, 0);
      int edges = 0;
      for (int row = 0; row < size; ++row) {
        final List<Move> moves = moves(row);
        moves.sort((a, b) -> Long.compare(a.mProfile, b.mProfile));
        long previous = -1;
        int states = profiles.length();
        for (final Move move : moves) {
          if (move.mProfile != previous) {
            profiles.set(states++, move.mProfile);
            previous = move.mProfile;
          }
          edges = Math.addExact(edges, 1);
          edgeStarts.set(states, edges);
        }
        mRowStarts[row + 1] = states;
      }
      mProfiles = profiles.toArray();
      mEdgeStarts = edgeStarts.toArray();
      mTargets = new int[edges];
      final int[] cursor = mEdgeStarts.clone();
      for (int row = 0; row < size; ++row) {
        for (final Move move : moves(row)) {
          // Legality is unchanged when the two rows are exchanged; this
          // profile therefore exists at both endpoints of the edge.
          final int from = index(row, move.mProfile);
          mTargets[cursor[from]++] = index(move.mRow, move.mProfile);
        }
      }
    }

    private int index(final int row, final long profile) {
      return Arrays.binarySearch(mProfiles, mRowStarts[row], mRowStarts[row + 1], profile);
    }

    private List<Move> moves(final int row) {
      final List<Move> moves = new ArrayList<>();
      for (int first = 0; first < mQ; ++first) {
        append(moves, row / mQ, mWidth - 1, row % mQ + first, 0, first, mQ, 0);
      }
      return moves;
    }

    private void append(final List<Move> moves, final int top, final int left, final int prevColumn,
                        final int lastRank, final int row, final int place, final long profile) {
      if (left == 0) {
        moves.add(new Move(row, profile));
        return;
      }
      final int a = top % mQ;
      for (int b = 0; b < mQ; ++b) {
        final int rank = mRanks[prevColumn + a + b];
        if (rank >= lastRank) {
          append(moves, top / mQ, left - 1, a + b, rank, row + place * b, place * mQ, (profile << mField) | rank);
        }
      }
    }

    private Z predecessors(final int start, final int end, final long upper) {
      Z total = Z.ZERO;
      for (int k = start; k < end; ++k) {
        // Each field has a guard bit. Subtraction is independent between
        // fields, and a set guard means that old rank <= new rank.
        if ((((upper | mGuard) - mProfiles[k]) & mGuard) == mGuard) {
          total = total.add(mState[k]);
        }
      }
      return total;
    }

    private Z extendRow() {
      final Z[] next = new Z[mProfiles.length];
      if (mState == null) {
        for (int k = 0; k < next.length; ++k) {
          next[k] = Z.valueOf(mEdgeStarts[k + 1] - mEdgeStarts[k]);
        }
      } else {
        Arrays.fill(next, Z.ZERO);
        for (int row = 0; row < mRowStarts.length - 1; ++row) {
          final int start = mRowStarts[row];
          final int end = mRowStarts[row + 1];
          for (int k = start; k < end; ++k) {
            final Z value = predecessors(start, end, mProfiles[k]);
            for (int e = mEdgeStarts[k]; e < mEdgeStarts[k + 1]; ++e) {
              final int dest = mTargets[e];
              next[dest] = next[dest].add(value);
            }
          }
        }
      }
      mState = next;
      Z total = Z.ZERO;
      for (final Z value : next) {
        total = total.add(value);
      }
      return total;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        final Z next = extendRow();
        if (++mHeight - 2 == counts.size()) {
          counts.add(next);
        }
      }
    }
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 2) {
      return Z.valueOf(mQ).pow((long) rows * cols);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 2) {
      Transfer transfer = mTransfers.get(width);
      if (transfer == null) {
        transfer = new Transfer(width);
        if (transfer.mTargets.length <= CACHED_EDGES) {
          while (mCached + transfer.mTargets.length > CACHED_EDGES || mTransfers.size() >= 16) {
            final int oldest = mTransfers.keySet().iterator().next();
            mCached -= mTransfers.remove(oldest).mTargets.length;
          }
          mTransfers.put(transfer.mWidth, transfer);
          mCached += transfer.mTargets.length;
        }
      }
      transfer.extend(height, counts);
    }
    return counts.get(height - 2);
  }
}
