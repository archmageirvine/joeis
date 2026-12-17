package irvine.oeis.games;

import java.util.BitSet;

import irvine.oeis.FiniteSequence;

/**
 * Positions reachable from the central vacancy in English peg solitaire.
 * @author Gregory Morse
 */
public class EnglishPegSolitaire extends FiniteSequence {

  /** Board statistics, with or without identifying symmetries. */
  protected enum Count { CLASSES, WINNING_CLASSES, BOARDS, TERMINAL, WINNING }

  private static final long CENTER = 1L << 16;
  private static final int MASK = (1 << 29) - 1;

  private static final class Search {
    private final long[][] mImages = new long[3][2048 * 8];
    private final BitSet mStates = new BitSet(1 << 30);
    // Each of the 38 triples has at most one legal jump direction.
    private final long[] mJumps = new long[38];
    private final long[][] mForward = new long[3][2048];
    private final long[][] mBackward = new long[3][2048];
    private int mNext = 0;
    private final int[][] mCounts = {new int[33], new int[33], new int[32], new int[32], new int[32]};

    private Search() {
      final long[][] bit = new long[7][7];
      int k = 0;
      for (int i = 0; i < 7; ++i) {
        for (int j = 0; j < 7; ++j) {
          if (Math.abs(i - 3) <= 1 || Math.abs(j - 3) <= 1) {
            bit[i][j] = 1L << k++;
          }
        }
      }
      // Omit a 2-by-2 block from the lookup key. For either coordinate the
      // patterns 101 and 011 repeated modulo 3 have even sum on every triple.
      // Their four outer products give invariant parities determining the block.
      swap(bit, 0, 2, 6, 4);
      swap(bit, 0, 3, 6, 3);
      swap(bit, 1, 2, 6, 2);
      swap(bit, 1, 3, 5, 4);
      for (int i = 0; i < 7; ++i) {
        for (int j = 0; j < 7; ++j) {
          if (bit[i][j] != 0) {
            if (i < 5 && bit[i + 2][j] != 0) {
              jumps(bit[i][j], bit[i + 1][j], bit[i + 2][j]);
            }
            if (j < 5 && bit[i][j + 2] != 0) {
              jumps(bit[i][j], bit[i][j + 1], bit[i][j + 2]);
            }
            final int pos = Long.numberOfTrailingZeros(bit[i][j]);
            int r = i;
            int c = j;
            for (int s = 0; s < 8; s += 2) {
              final long[] table = mImages[pos / 11];
              for (int v = 0; v < 2048; ++v) {
                if ((v & (1 << (pos % 11))) != 0) {
                  table[8 * v + s] |= bit[r][c];
                  table[8 * v + s + 1] |= bit[c][r];
                }
              }
              final int t = r;
              r = c;
              c = 6 - t;
            }
          }
        }
      }
    }

    private static void swap(final long[][] bit, final int i, final int j, final int r, final int c) {
      final long t = bit[i][j];
      bit[i][j] = bit[r][c];
      bit[r][c] = t;
    }

    private void jumps(final long a, final long b, final long c) {
      final long jump = a | b | c;
      mJumps[mNext] = jump;
      // A jump is legal if all three chunks of the board match its pattern.
      for (int i = 0; i < 3; ++i) {
        final long mask = jump & (2047L << (11 * i));
        for (int v = 0; v < 2048; ++v) {
          final long bits = ((long) v << (11 * i)) & mask;
          if (bits == ((a | b) & mask)) {
            mForward[i][v] |= 1L << mNext;
          }
          if (bits == ((b | c) & mask)) {
            mBackward[i][v] |= 1L << mNext;
          }
        }
      }
      ++mNext;
    }

    private boolean visit(final long board, final int n) {
      final int a = (int) (board & 2047) * 8;
      final int b = (int) ((board >>> 11) & 2047) * 8;
      final int c = (int) (board >>> 22) * 8;
      int least = (int) board & MASK;
      int stabilizer = 1;
      for (int s = 1; s < 8; ++s) {
        final long image = mImages[0][a + s] | mImages[1][b + s] | mImages[2][c + s];
        if (image == board) {
          ++stabilizer;
        }
        least = Math.min(least, (int) image & MASK);
      }
      final int key = least << 1;
      if (mStates.get(key)) {
        return mStates.get(key + 1);
      }
      mStates.set(key);
      final int orbit = 8 / stabilizer;
      ++mCounts[Count.CLASSES.ordinal()][n];
      mCounts[Count.BOARDS.ordinal()][n] += orbit;
      final long moves = (mForward[0][a / 8] & mForward[1][b / 8] & mForward[2][c / 8])
        | (mBackward[0][a / 8] & mBackward[1][b / 8] & mBackward[2][c / 8]);
      boolean win = board == CENTER;
      for (long t = moves; t != 0; t &= t - 1) {
        win |= visit(board ^ mJumps[Long.numberOfTrailingZeros(t)], n + 1);
      }
      if (moves == 0) {
        mCounts[Count.TERMINAL.ordinal()][n] += orbit;
      }
      if (win) {
        mStates.set(key + 1);
        ++mCounts[Count.WINNING_CLASSES.ordinal()][n];
        mCounts[Count.WINNING.ordinal()][n] += orbit;
      }
      return win;
    }
  }

  private static int[][] counts() {
    final Search search = new Search();
    search.visit(((1L << 33) - 1) ^ CENTER, 0);
    return search.mCounts;
  }

  private static final int[][] COUNTS = counts();

  /** Construct the sequence for a given statistic. */
  protected EnglishPegSolitaire(final Count count) {
    super(0, FINITE, COUNTS[count.ordinal()]);
  }
}
