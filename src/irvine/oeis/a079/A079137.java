package irvine.oeis.a079;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A079137 Number of (undirected) Hamiltonian paths on the 4 X n knight graph.
 * @author Gregory Morse
 */
public class A079137 extends Sequence1 {

  // Add a distinguished vertex joined to the two endpoints. Each path
  // then gives exactly one undirected cycle, without a choice of direction.
  private static final int FULL = 15;
  private final int mWidth;
  private final int mLast;
  private final int[][] mMoves;
  private final Z[] mDone = {Z.ZERO, Z.ZERO, Z.ZERO};
  private Map<Long, Z> mStates = new HashMap<>();

  /** Construct the sequence. */
  public A079137() {
    this(4);
  }

  protected A079137(final int width) {
    mWidth = width;
    mLast = 2 * width + 2;
    mMoves = new int[width][];
    for (int r = 0; r < width; ++r) {
      final int[] moves = new int[5];
      int k = 1; // Slot zero is the distinguished vertex.
      for (int s = 0; s < width; ++s) {
        final int d = Math.abs(r - s);
        if (d == 1 || d == 2) {
          moves[k++] = 1 + (3 - d) * width + s - r;
        }
      }
      mMoves[r] = Arrays.copyOf(moves, k);
    }
    mStates.put(0L, Z.ONE);
  }

  // Each nibble is zero for an unused vertex, FULL for degree two, or
  // one plus the index of the other endpoint of the same unfinished path.
  private int get(final long state, final int i) {
    return (int) (state >>> (4 * i)) & FULL;
  }

  private long set(final long state, final int i, final int value) {
    return state ^ ((long) (get(state, i) ^ value) << (4 * i));
  }

  private long advance(final long state) {
    long next = 0;
    for (int i = 0; i <= mLast; ++i) {
      if (i != 1) {
        final int v = get(state, i);
        final int label = v > 1 && v != FULL ? v - 1 : v;
        next |= (long) label << (4 * (i == 0 ? 0 : i - 1));
      }
    }
    return next;
  }

  private void close(final long state, final int row, final Z count) {
    // A cycle is valid only if it fills an integral number of columns.
    int i = 0;
    while (i <= mLast && get(state, i) == FULL) {
      ++i;
    }
    final int length = row + i - 1;
    if (i > 0 && length % mWidth == 0 && (state >>> (4 * i)) == 0) {
      final int k = length / mWidth - 1;
      mDone[k] = mDone[k].add(count);
    }
  }

  private void extend(final long state, final int row, final int start, final Z count) {
    final int a = get(state, 1);
    if (a == FULL) {
      mStates.merge(advance(state), count, Z::add);
      return;
    }
    for (int k = start; k < mMoves[row].length; ++k) {
      final int j = mMoves[row][k];
      final int b = get(state, j);
      if (b != FULL) {
        final long s = set(set(state, 1, FULL), j, FULL);
        if (a == j + 1) {
          close(s, row, count);
        } else {
          final int u = a == 0 ? 1 : a - 1;
          final int v = b == 0 ? j : b - 1;
          extend(set(set(s, u, v + 1), v, u + 1), row, k + 1, count);
        }
      }
    }
  }

  @Override
  public Z next() {
    for (int r = 0; r < mWidth; ++r) {
      final Map<Long, Z> prev = mStates;
      mStates = new HashMap<>();
      for (final Map.Entry<Long, Z> e : prev.entrySet()) {
        extend(e.getKey(), r, 0, e.getValue());
      }
    }
    final Z result = mDone[0];
    mDone[0] = mDone[1];
    mDone[1] = mDone[2];
    mDone[2] = Z.ZERO;
    return result;
  }
}
