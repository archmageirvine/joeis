package irvine.oeis;

import irvine.math.z.Z;

/**
 * Greedy chess-move coloring of a counterclockwise square spiral.
 * @author Gregory Morse
 */
public class GreedySquareSpiral extends AbstractSequence {

  /** Which moves prohibit a value at the next cell. */
  protected enum Rule {
    /** Rows, columns, and diagonals. */
    QUEEN,
    /** Rows and columns. */
    ROOK,
    /** Adjacent king moves. */
    KING,
    /** Knight moves. */
    KNIGHT,
    /** Queen or knight moves. */
    MAHARAJA
  }

  private static final int[][] KING_MOVES = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
  private static final int[][] KNIGHT_MOVES = {{-2, -1}, {-2, 1}, {-1, -2}, {-1, 2}, {1, -2}, {1, 2}, {2, -1}, {2, 1}};
  private final int mFirst;
  private final GreedyLineMex mLines;
  private final GreedyLineMex.LowQueenColors mLowColors;
  private final int[][] mMoves;
  private final int[][] mRings = {new int[1], null, null};
  private boolean mOrigin = true;
  private long mX = 0;
  private long mY = 0;
  private int mRadius = 0;
  private int mDirection = 0;
  private long mLength = 1;
  private long mRemaining = 1;

  /**
   * Construct the spiral.
   * @param offset sequence offset
   * @param first least possible color
   * @param rule blocking chess piece
   */
  protected GreedySquareSpiral(final int offset, final int first, final Rule rule) {
    this(offset, first, rule, 0);
  }

  private GreedySquareSpiral(final int offset, final int first, final Rule rule, final int colors) {
    super(offset);
    mFirst = first;
    mLowColors = colors == 0 ? null : new GreedyLineMex.LowQueenColors(colors);
    mMoves = rule == Rule.KING ? KING_MOVES : rule == Rule.KNIGHT || rule == Rule.MAHARAJA ? KNIGHT_MOVES : null;
    mLines = mLowColors == null && (mMoves == null || rule == Rule.MAHARAJA) ? new GreedyLineMex(rule != Rule.ROOK) : null;
  }

  /**
   * The horizontal coordinate of the last cell.
   * @return coordinate
   */
  public long x() {
    return mX;
  }

  /**
   * The vertical coordinate of the last cell.
   * @return coordinate
   */
  public long y() {
    return mY;
  }

  private void move() {
    switch (mDirection) {
      case 0:
        ++mX;
        break;
      case 1:
        ++mY;
        break;
      case 2:
        --mX;
        break;
      default:
        --mY;
        break;
    }
    if (--mRemaining == 0) {
      mDirection = (mDirection + 1) & 3;
      if ((mDirection & 1) == 0) {
        ++mLength;
      }
      mRemaining = mLength;
    }
  }

  private static int index(final int radius, final long x, final long y) {
    if (radius == 0) {
      return 0;
    }
    if (y == -radius) {
      return Math.toIntExact(7L * radius + x - 1);
    }
    if (x == -radius) {
      return Math.toIntExact(5L * radius - y - 1);
    }
    if (y == radius) {
      return Math.toIntExact(3L * radius - x - 1);
    }
    return Math.toIntExact(radius + y - 1);
  }

  private int neighborhoodMex() {
    final int radius = Math.toIntExact(Math.max(Math.abs(mX), Math.abs(mY)));
    if (radius > mRadius) {
      mRings[radius % 3] = new int[Math.multiplyExact(8, radius)];
      mRadius = radius;
    }
    int prohibited = 0;
    // Both possible local moves reach at most two rings back.
    for (final int[] move : mMoves) {
      final long x = mX + move[0];
      final long y = mY + move[1];
      final long r = Math.max(Math.abs(x), Math.abs(y));
      if (r <= radius) {
        final int stored = mRings[(int) (r % 3)][index((int) r, x, y)];
        if (stored != 0) {
          if (mLines == null) {
            prohibited |= 1 << (stored - 1);
          } else {
            mLines.exclude(stored - 1);
          }
        }
      }
    }
    final int value = mLines == null ? Integer.numberOfTrailingZeros(~prohibited) : mLines.fill(mX, mY);
    mRings[radius % 3][index(radius, mX, mY)] = value + 1;
    return value;
  }

  private int nextColor() {
    if (mOrigin) {
      mOrigin = false;
    } else {
      move();
    }
    if (mLowColors != null) {
      return mFirst + mLowColors.fill(mX, mY);
    }
    return mFirst + (mMoves != null ? neighborhoodMex() : mLines.fill(mX, mY));
  }

  @Override
  public Z next() {
    return Z.valueOf(nextColor());
  }

  /**
   * Positions of a given positive color in the greedy queen spiral.
   */
  public static class ColorPosition extends AbstractSequence {
    private final GreedySquareSpiral mSpiral;
    private final int mColor;
    private long mPosition = -1;

    /**
     * Construct the position sequence.
     * @param offset sequence offset
     * @param color target color, using colors from 1
     */
    protected ColorPosition(final int offset, final int color) {
      super(offset);
      mColor = color;
      mSpiral = new GreedySquareSpiral(0, 1, Rule.QUEEN, color);
    }

    @Override
    public Z next() {
      do {
        ++mPosition;
      } while (mSpiral.nextColor() != mColor);
      return Z.valueOf(mPosition);
    }
  }
}
