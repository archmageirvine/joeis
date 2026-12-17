package irvine.oeis.array;

import java.nio.LongBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Distinct occupancies under local restrictions on consecutive moves.
 * @author Gregory Morse
 */
public class TurnRestrictedOccupancies extends UpperLeftTriangle {

  private final boolean mVertical;
  private final boolean mDiagonal;
  private final boolean mAntidiagonal;
  private final boolean mStay;
  private final boolean mStraight;
  private final boolean mLeft;
  private final boolean mReverse;

  /**
   * Horizontal moves are always allowed.
   * @param vertical allow vertical moves
   * @param diagonal allow diagonal moves
   * @param antidiagonal allow antidiagonal moves
   * @param stay allow stationary pieces
   * @param straight allow straight continuations
   * @param left allow left turns
   * @param reverse allow reciprocal moves
   */
  public TurnRestrictedOccupancies(final boolean vertical, final boolean diagonal, final boolean antidiagonal, final boolean stay, final boolean straight, final boolean left, final boolean reverse) {
    super(1);
    hasRAM(true);
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
    mStay = stay;
    mStraight = straight;
    mLeft = left;
    mReverse = reverse;
  }

  // Number the compass directions clockwise starting at north.
  private static final int[] DR = {-1, -1, 0, 1, 1, 1, 0, -1};
  private static final int[] DC = {0, 1, 1, 1, 0, -1, -1, -1};

  private boolean allowed(final int d) {
    switch (d & 3) {
      case 0:
        return mVertical;
      case 1:
        return mAntidiagonal;
      case 2:
        return true;
      default:
        return mDiagonal;
    }
  }

  private boolean compatible(final int from, final int to) {
    final int turn = (to - from + 4) & 7;
    return to == 8 || ((turn != 0 || mStraight) && (turn != 4 || mReverse) && (turn <= 4 || mLeft));
  }

  // At each cell choose one outgoing move, then any subset of compatible
  // incoming moves. Each undirected edge has a slot with one bit per direction.
  private Map<LongBuffer, Z> step(final Map<LongBuffer, Z> current, final long[] before, final long[] after, final long[] blocked, final long[] forbidden) {
    long mask = 0;
    for (final long edge : before) {
      mask |= edge;
    }
    final Map<LongBuffer, Z> next = new HashMap<>();
    final long[][] groups = new long[10][16];
    final int[] sizes = new int[10];
    for (final Map.Entry<LongBuffer, Z> e : current.entrySet()) {
      Arrays.fill(sizes, 0);
      for (final long state : e.getKey().array()) {
        final long past = state & mask;
        // A later neighbor may already have used its outgoing edge or
        // received an incompatible move from a previously processed cell.
        long choices = 0;
        for (int d = 0; d < 8; ++d) {
          if ((state & blocked[d]) == 0) {
            choices |= after[d] & 0xAAAAAAAAAAAAAAAAL;
          }
        }
        for (int to = 0; to < (mStay ? 9 : 8); ++to) {
          if (to < 8 && ((before[to] | after[to]) == 0 || (state & forbidden[to]) != 0)) {
            continue;
          }
          final long outgoing = to == 8 ? 0 : before[to] & 0xAAAAAAAAAAAAAAAAL;
          if ((past & 0xAAAAAAAAAAAAAAAAL) != outgoing) {
            continue;
          }
          long available = 0;
          long valid = 0;
          for (int from = 0; from < 8; ++from) {
            if (compatible(from, to)) {
              valid |= before[from];
              available |= after[from] & choices;
            }
          }
          if ((past & ~valid & 0x5555555555555555L) != 0) {
            continue;
          }
          final int count = Long.bitCount(past & ~outgoing) + (to == 8 ? 1 : 0);
          final long base = (state & ~mask) | (to == 8 ? 0 : after[to] & 0x5555555555555555L);
          long in = available;
          while (true) {
            final int group = count + Long.bitCount(in);
            if (sizes[group] == groups[group].length) {
              groups[group] = Arrays.copyOf(groups[group], Math.multiplyExact(2, sizes[group]));
            }
            groups[group][sizes[group]++] = base | in;
            if (in == 0) {
              break;
            }
            in = (in - 1) & available;
          }
        }
      }
      // Keep only a sorted primitive array per set of possible boundaries.
      for (int i = 0; i < sizes.length; ++i) {
        if (sizes[i] > 0) {
          final long[] states = groups[i];
          Arrays.sort(states, 0, sizes[i]);
          int size = 1;
          for (int j = 1; j < sizes[i]; ++j) {
            if (states[j] != states[size - 1]) {
              states[size++] = states[j];
            }
          }
          next.merge(LongBuffer.wrap(Arrays.copyOf(states, size)), e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int[] index = new int[n * k];
    if (!mVertical && !mDiagonal && k <= 2 * n) {
      // Both horizontal and antidiagonal moves change 2r+c by one.
      int pos = 0;
      for (int t = 0; t < 2 * n + k; ++t) {
        for (int r = Math.min(t / 2, n - 1); r >= 0 && t - 2 * r < k; --r) {
          index[r * k + t - 2 * r] = pos++;
        }
      }
    } else {
      for (int i = 0; i < index.length; ++i) {
        index[i] = n >= k ? i : (i % k) * n + i / k;
      }
    }
    final int[] cells = new int[index.length];
    for (int i = 0; i < index.length; ++i) {
      cells[index[i]] = i;
    }
    final long[][] before = new long[index.length][8];
    long free = 0x5555555555555555L;
    Map<LongBuffer, Z> current = Map.of(LongBuffer.allocate(1), Z.ONE);
    for (final int i : cells) {
      for (final long edge : before[i]) {
        free |= edge & 0x5555555555555555L;
      }
      final long[] after = new long[8];
      final long[] blocked = new long[8];
      final long[] forbidden = new long[8];
      for (int d = 0; d < 8; ++d) {
        final int r = i / k + DR[d];
        final int c = i % k + DC[d];
        final int j = r * k + c;
        if (allowed(d) && r >= 0 && r < n && c >= 0 && c < k && index[j] > index[i]) {
          if (free == 0) {
            throw new UnsupportedOperationException();
          }
          after[d] = 3 * Long.lowestOneBit(free);
          // Check both ends of a move, including a possible reversal.
          for (int h = 0; h < 8; ++h) {
            blocked[d] |= before[j][h] & 0xAAAAAAAAAAAAAAAAL;
            if (!compatible(h, d ^ 4)) {
              blocked[d] |= before[j][h] & 0x5555555555555555L;
            }
            if (!compatible(d ^ 4, h)) {
              forbidden[d] |= before[j][h] & 0xAAAAAAAAAAAAAAAAL;
            }
          }
          before[j][d ^ 4] = after[d];
          free &= free - 1;
        }
      }
      current = step(current, before[i], after, blocked, forbidden);
    }
    return current.getOrDefault(LongBuffer.allocate(1), Z.ZERO);
  }
}
