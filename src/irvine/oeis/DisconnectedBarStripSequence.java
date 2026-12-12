package irvine.oeis;

import java.util.function.Consumer;

import irvine.math.z.Z;

/**
 * Counts tilings with a symmetric disconnected bar in either orientation.
 * @author Gregory Morse
 */
public class DisconnectedBarStripSequence extends CachedProfileStripSequence {

  private final int mWidth;
  private final long mColumn;
  private final long mVertical;
  private final Z mHorizontal;
  private final int[] mOffsets;

  /**
   * Select the strip and the occupied positions of the tile.
   * @param width strip width
   * @param shape string of occupied cells 'o' and holes '_'
   */
  public DisconnectedBarStripSequence(final int width, final String shape) {
    if (width < 1 || width >= Long.SIZE - 1 || shape.length() >= Long.SIZE - 1
      || !shape.matches("o[o_]*o") || !shape.contentEquals(new StringBuilder(shape).reverse())) {
      throw new IllegalArgumentException("Expected a symmetric two-orientation bar on a supported strip");
    }
    mWidth = width;
    mColumn = (1L << width) - 1;
    mOffsets = new int[(int) shape.chars().filter(c -> c == 'o').count()];
    long vertical = 0;
    Z horizontal = Z.ZERO;
    int k = 0;
    for (int x = 0; x < shape.length(); ++x) {
      if (shape.charAt(x) == 'o') {
        mOffsets[k++] = x;
        vertical |= 1L << x;
        horizontal = horizontal.setBit(x * width);
      }
    }
    mVertical = vertical;
    mHorizontal = horizontal;
  }

  private void complete(final Z profile, final long canHorizontal, long starts,
                        final long needed, final long vertical, final Consumer<Z> emit) {
    if (needed == 0) {
      final long horizontal = canHorizontal & ~vertical;
      emit.accept(profile.or(mHorizontal.multiply(horizontal)).shiftRight(mWidth));
    }
    while (starts != 0) {
      final long first = starts & -starts;
      starts ^= first;
      final long placement = first * mVertical;
      if ((placement & vertical) == 0) {
        complete(profile, canHorizontal, starts, needed & ~placement, vertical | placement, emit);
      }
    }
  }

  @Override
  protected void transitions(final Z profile, final Consumer<Z> emit) {
    final long free = mColumn & ~profile.longValue();
    long canHorizontal = free;
    long starts = free;
    for (int k = 1; k < mOffsets.length; ++k) {
      final int x = mOffsets[k];
      canHorizontal &= ~profile.shiftRight(x * mWidth).longValue();
      starts &= free >>> x;
    }
    // Every free cell in the current column is assigned either a
    // vertical piece or its uniquely anchored horizontal piece.
    complete(profile, canHorizontal, starts, free ^ canHorizontal, 0, emit);
  }
}
