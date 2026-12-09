package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary rectangles whose adjacent square blocks have unequal
 * diagonal minus antidiagonal sums, for both side lengths two and three.
 * @author Gregory Morse
 */
public class UnequalCornerScoreArray extends UpperLeftTriangle {

  private static final int DIGITS = 3;
  private static final int DIGIT_MASK = (1 << DIGITS) - 1;
  private final Map<Integer, Strip> mSmall = new HashMap<>();
  private Strip mLarge;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   */
  public UnequalCornerScoreArray(final int offset, final int row, final int col) {
    super(offset, row, col, -1);
    hasRAM(true);
  }

  private final class Strip extends MemorySequence {
    private final class Options {
      private final int mLength;
      private final long[][] mScores;
      private final long[][] mChoices;

      private Options(final int span) {
        mLength = mWidth - span;
        mScores = new long[mRows][mRows];
        mChoices = new long[mRows][mChunks * (1 + 5 * mLength)];
        for (int a = 0; a < mRows; ++a) {
          for (int b = 0; b < mRows; ++b) {
            long scores = 0;
            boolean horizontal = true;
            int previous = -1;
            final int piece = b / Long.SIZE;
            final long bit = 1L << (b % Long.SIZE);
            for (int c = 0; c < mLength; ++c) {
              final int s = 2 + (a >>> c & 1) + (b >>> (c + span) & 1) - (a >>> (c + span) & 1) - (b >>> c & 1);
              horizontal &= previous != s;
              mChoices[a][(1 + 5 * c + s) * mChunks + piece] |= bit;
              scores |= (long) s << (DIGITS * c);
              previous = s;
            }
            if (horizontal) {
              mChoices[a][piece] |= bit;
            }
            mScores[a][b] = scores;
          }
        }
      }

      private long allow(final int top, final int piece, final long scores) {
        final long[] choices = mChoices[top];
        long result = choices[piece];
        if (scores >= 0) {
          for (int c = 0; c < mLength && result != 0; ++c) {
            final int s = (int) (scores >>> (DIGITS * c)) & DIGIT_MASK;
            result &= ~choices[(1 + 5 * c + s) * mChunks + piece];
          }
        }
        return result;
      }
    }

    private final int mWidth;
    private final int mRows;
    private final int mMask;
    private final int mChunks;
    private final Options mSmallBlocks;
    private final Options mLargeBlocks;
    private final int[] mReverse;
    private Map<Long, Z> mCounts;
    private int mHeight;

    private Strip(final int width) {
      super(1);
      mWidth = width;
      mRows = 1 << width;
      mMask = mRows - 1;
      mChunks = (mRows + Long.SIZE - 1) / Long.SIZE;
      mSmallBlocks = new Options(1);
      mLargeBlocks = new Options(2);
      mReverse = new int[mRows];
      for (int i = 0; i < mRows; ++i) {
        mReverse[i] = Integer.reverse(i) >>> (Integer.SIZE - width);
      }
    }

    private long canonical(final int a, final int b, final int c, final boolean triple) {
      final long twice = triple ? (long) a << (2 * mWidth) : 0;
      final long normal = twice | (long) b << mWidth | c;
      final long reflected = (triple ? (long) mReverse[a] << (2 * mWidth) : 0) | (long) mReverse[b] << mWidth | mReverse[c];
      final long mask = (1L << ((triple ? 3 : 2) * mWidth)) - 1;
      return Math.min(Math.min(normal, reflected), Math.min(mask ^ normal, mask ^ reflected));
    }

    private void seed(final Map<Long, Z> next) {
      for (int c = 0; c < mRows; ++c) {
        for (int piece = 0; piece < mChunks; ++piece) {
          for (long bits = mSmallBlocks.allow(c, piece, -1); bits != 0; bits &= bits - 1) {
            final int d = piece * Long.SIZE + Long.numberOfTrailingZeros(bits);
            next.merge(canonical(0, c, d, false), Z.ONE, Z::add);
          }
        }
      }
    }

    private void step(final Map<Long, Z> next) {
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long key = e.getKey();
        final int a = (int) (key >>> (2 * mWidth));
        final int b = (int) (key >>> mWidth) & mMask;
        final int c = (int) key & mMask;
        final long scores2 = mSmallBlocks.mScores[b][c];
        final long scores3 = mHeight == 3 ? -1 : mLargeBlocks.mScores[a][c];
        for (int piece = 0; piece < mChunks; ++piece) {
          final long choices = mSmallBlocks.allow(c, piece, scores2) & mLargeBlocks.allow(b, piece, scores3);
          for (long bits = choices; bits != 0; bits &= bits - 1) {
            final int d = piece * Long.SIZE + Long.numberOfTrailingZeros(bits);
            next.merge(canonical(b, c, d, true), e.getValue(), Z::add);
          }
        }
      }
    }

    @Override
    protected Z computeNext() {
      if (++mHeight == 1) {
        return Z.ONE.shiftLeft(mWidth);
      }
      final Map<Long, Z> next = new HashMap<>();
      if (mHeight == 2) {
        seed(next);
      } else {
        step(next);
      }
      mCounts = next;
      Z total = Z.ZERO;
      for (final Z n : next.values()) {
        total = total.add(n);
      }
      return total;
    }
  }

  private int score(final int[][] board, final int r, final int c, final int span) {
    return board[r - span][c - span] + board[r][c] - board[r - span][c] - board[r][c - span];
  }

  private boolean allowed(final int[][] board, final int r, final int c, final int span) {
    if (r < span || c < span) {
      return true;
    }
    final int s = score(board, r, c, span);
    return (r == span || s != score(board, r - 1, c, span)) && (c == span || s != score(board, r, c - 1, span));
  }

  private Z literal(final int[][] board, final int r, final int c) {
    if (r == board.length) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int value = 0; value < 2; ++value) {
      board[r][c] = value;
      if (allowed(board, r, c, 1) && allowed(board, r, c, 2)) {
        total = total.add(c + 1 == board[r].length ? literal(board, r + 1, 0) : literal(board, r, c + 1));
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    if (width < 2) {
      return Z.ONE.shiftLeft((long) n * k);
    }
    if (width <= 5) {
      return mSmall.computeIfAbsent(width, Strip::new).a(height);
    }
    if (width <= 9) {
      if (mLarge == null || mLarge.mWidth != width) {
        mLarge = new Strip(width);
      }
      return mLarge.a(height);
    }
    return literal(new int[n][k], 0, 0);
  }
}
