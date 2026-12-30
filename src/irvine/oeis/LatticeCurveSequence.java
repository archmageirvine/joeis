package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.IntSupplier;

import irvine.math.z.Z;

/**
 * One coordinate of a walk on a square or triangular lattice.
 * @author Gregory Morse
 */
public class LatticeCurveSequence extends Sequence0 {

  private static final int[][] SQUARE = {{1, 0, -1, 0}, {0, 1, 0, -1}};
  private static final int[][] TRIANGULAR = {{1, 0, -1, -1, 0, 1}, {0, 1, 1, 0, -1, -1}};

  private final int[] mSteps;
  private final IntSupplier mDirection;
  private Z mPosition = Z.ZERO;

  /**
   * Construct the coordinate sequence starting at the origin.
   * @param y use the second coordinate
   * @param triangular use turns of 60 rather than 90 degrees
   * @param direction successive step directions, counterclockwise from the positive x-axis
   */
  protected LatticeCurveSequence(final boolean y, final boolean triangular, final IntSupplier direction) {
    mSteps = (triangular ? TRIANGULAR : SQUARE)[y ? 1 : 0];
    mDirection = direction;
  }

  private static final class Frame {
    private final String mWord;
    private final int mDepth;
    private int mIndex;

    private Frame(final String word, final int depth) {
      mWord = word;
      mDepth = depth;
    }
  }

  /**
   * Walk the fixed point of a substitution starting with A.
   * A and B expand, F always moves, and + and - turn left and right.
   * @param y use the second coordinate
   * @param triangular use turns of 60 rather than 90 degrees
   * @param a replacement for A, beginning with A
   * @param b replacement for B
   */
  protected LatticeCurveSequence(final boolean y, final boolean triangular, final String a, final String b) {
    this(y, triangular, new IntSupplier() {
      private final Deque<Frame> mStack = new ArrayDeque<>();
      private final String mSuffix = a.substring(1);
      private int mLevel = -1;
      private int mHeading;

      @Override
      public int getAsInt() {
        while (true) {
          if (mStack.isEmpty()) {
            // The previous level is the prefix A. Expand only what follows it.
            mStack.push(mLevel < 0 ? new Frame("A", 0) : new Frame(mSuffix, mLevel));
            ++mLevel;
          }
          final Frame f = mStack.peek();
          if (f.mIndex == f.mWord.length()) {
            mStack.pop();
            continue;
          }
          final char c = f.mWord.charAt(f.mIndex++);
          if (c == '+' || c == '-') {
            mHeading = Math.floorMod(mHeading + (c == '+' ? 1 : -1), triangular ? 6 : 4);
          } else if (f.mDepth == 0 || c == 'F') {
            return mHeading;
          } else {
            mStack.push(new Frame(c == 'A' ? a : b, f.mDepth - 1));
          }
        }
      }
    });
    if (a.length() < 2 || !a.startsWith("A")) {
      throw new IllegalArgumentException("Expected a growing substitution starting with A");
    }
  }

  @Override
  public Z next() {
    final Z result = mPosition;
    mPosition = result.add(mSteps[Math.floorMod(mDirection.getAsInt(), mSteps.length)]);
    return result;
  }
}
