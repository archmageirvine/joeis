package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;

/**
 * Players take turns placing knights greedily on the square spiral.
 * @author Gregory Morse
 */
public class SpiralKnightGame extends AbstractSequence {

  /** Which knights oppose the player, and where the search starts. */
  public enum Rule {
    /** All other players. */
    STANDARD,
    /** Only the previous player in cyclic order. */
    CYCLIC,
    /** All other players, starting after the last placement. */
    FORWARD
  }

  /** Statistic of the game. */
  public enum Output {
    /** Cells occupied by the selected player. */
    POSITION,
    /** Number of knights of the selected player in each square shell. */
    SHELL,
    /** Permanently empty cells. */
    EMPTY,
    /** Placement turn by cell, or zero. */
    TURN,
    /** Placement turns in cell order, omitting empty cells. */
    OCCUPIED,
    /** Signed placement number within the player's own moves. */
    SIGNED_TURN,
    /** Signed cell index in placement order. */
    SIGNED_MOVE,
    /** Signed cell index in cell order. */
    SIGNED_CELL,
    /** Black minus red knights up to a given cell. */
    BALANCE,
    /** Record moves minus nonrecord moves. */
    RECORDS,
    /** Black records minus red records. */
    RECORD_BALANCE
  }

  private static final Lattice BOARD = Lattices.KNIGHT;
  private final Map<Long, Long> mTurns = new HashMap<>();
  private final long[] mNext;
  private final int mPlayer;
  private final Rule mRule;
  private final Output mOutput;
  private long mTurn;
  private long mAfter;
  private long mCell;
  private long mShell;
  private long mRecord = -1;
  private long mBalance;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param players number of players
   * @param rule opposition rule
   * @param output statistic
   * @param player zero-based player for position sequences
   */
  public SpiralKnightGame(final int offset, final int players, final Rule rule, final Output output, final int player) {
    super(offset);
    mNext = new long[players];
    mPlayer = player;
    mRule = rule;
    mOutput = output;
  }

  private static long point(final long n) {
    final long r = ((long) Math.sqrt(n) + 1) / 2;
    final long d = 4 * r * (r + 1) - n;
    if (d < 2 * r) {
      return BOARD.toPoint(r - d, -r);
    } else if (d < 4 * r) {
      return BOARD.toPoint(-r, d - 3 * r);
    } else if (d < 6 * r) {
      return BOARD.toPoint(d - 5 * r, r);
    }
    return BOARD.toPoint(r, 7 * r - d);
  }

  private boolean allowed(final long p, final int player) {
    if (mTurns.containsKey(p)) {
      return false;
    }
    for (int k = 0; k < BOARD.neighbourCount(p); ++k) {
      final Long turn = mTurns.get(BOARD.neighbour(p, k));
      if (turn != null && (mRule == Rule.CYCLIC ? turn % mNext.length == player : (turn - 1) % mNext.length != player)) {
        return false;
      }
    }
    return true;
  }

  private long play() {
    final int player = (int) (mTurn % mNext.length);
    long n = mRule == Rule.FORWARD ? mAfter : mNext[player];
    while (!allowed(point(n), player)) {
      ++n;
    }
    mAfter = n + 1;
    mNext[player] = mAfter;
    mTurns.put(point(n), ++mTurn);
    return n;
  }

  // An illegal cell stays illegal. Once all cursors have passed a cell
  // its occupancy is final even when the moves are not in spiral order.
  private long turn(final long n) {
    for (int j = 0; j < mNext.length; ++j) {
      while (mNext[j] <= n) {
        play();
      }
    }
    return mTurns.getOrDefault(point(n), 0L);
  }

  private Z shell() {
    final long side = 2 * mShell + 1;
    final long end = side * side;
    long count = 0;
    while (mCell < end) {
      final long t = turn(mCell++);
      if (t != 0 && (t - 1) % mNext.length == mPlayer) {
        ++count;
      }
    }
    // All cursors have passed this shell. A knight can change shell by at most two.
    if (mShell >= 2) {
      final long oldSide = side - 4;
      for (long k = Math.max(0, oldSide - 2) * Math.max(0, oldSide - 2); k < oldSide * oldSide; ++k) {
        mTurns.remove(point(k));
      }
    }
    ++mShell;
    return Z.valueOf(count);
  }

  @Override
  public Z next() {
    switch (mOutput) {
      case SHELL:
        return shell();
      case POSITION:
        while (mTurn % mNext.length != mPlayer) {
          play();
        }
        return Z.valueOf(play());
      case SIGNED_MOVE:
        final long move = play();
        return Z.valueOf((mTurn & 1) == 1 ? move : -move);
      case RECORDS:
      case RECORD_BALANCE:
        final long n = play();
        if (n > mRecord) {
          mRecord = n;
          mBalance += mOutput == Output.RECORDS || (mTurn & 1) == 1 ? 1 : -1;
        } else if (mOutput == Output.RECORDS) {
          --mBalance;
        }
        return Z.valueOf(mBalance);
      default:
        break;
    }
    while (true) {
      final long cell = mCell++;
      final long t = turn(cell);
      final long sign = t == 0 ? 0 : ((t & 1) == 1 ? 1 : -1);
      switch (mOutput) {
        case EMPTY:
          if (t == 0) {
            return Z.valueOf(cell);
          }
          break;
        case OCCUPIED:
          if (t != 0) {
            return Z.valueOf(t);
          }
          break;
        case TURN:
          return Z.valueOf(t);
        case SIGNED_TURN:
          return Z.valueOf(sign * ((t + 1) / 2));
        case SIGNED_CELL:
          return Z.valueOf(sign * cell);
        case BALANCE:
          mBalance += sign;
          return Z.valueOf(mBalance);
        default:
          throw new IllegalStateException();
      }
    }
  }
}
