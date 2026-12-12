package irvine.oeis;

import java.util.function.Consumer;

import irvine.math.z.Z;

/**
 * Counts tilings of a strip with bars of one length in either orientation.
 * @author Gregory Morse
 */
public class StraightBarStripSequence extends CachedProfileStripSequence {

  private final int mBar;
  private final int mBits;
  private final Z mUnits;
  private final Z mSpan;

  /**
   * Define the strip width and the length of the bars.
   * @param width strip width
   * @param bar bar length
   */
  public StraightBarStripSequence(final int width, final int bar) {
    if (width < 1 || bar < 1) {
      throw new IllegalArgumentException("Invalid strip dimensions");
    }
    mBar = bar;
    mBits = Math.max(1, Integer.SIZE - Integer.numberOfLeadingZeros(bar - 1));
    final Z lane = Z.ONE.shiftLeft(mBits).subtract(1);
    mUnits = Z.ONE.shiftLeft(Math.multiplyExact(width, mBits)).subtract(1).divide(lane);
    mSpan = Z.ONE.shiftLeft(Math.multiplyExact(Math.min(bar, width), mBits)).subtract(1);
  }

  private void placements(Z starts, final Z otherwiseHorizontal, final Consumer<Z> emit) {
    emit.accept(otherwiseHorizontal);
    while (!starts.isZero()) {
      final int first = starts.getLowestSetBit();
      starts = starts.clearBit(first);
      final int end = first + Math.multiplyExact(mBar, mBits);
      final Z mask = mSpan.shiftLeft(first);
      placements(starts.shiftRight(end).shiftLeft(end),
        otherwiseHorizontal.xor(otherwiseHorizontal.and(mask)), emit);
    }
  }

  @Override
  protected void transitions(final Z profile, final Consumer<Z> emit) {
    Z nonempty = profile;
    for (int k = 1; k < mBits; ++k) {
      nonempty = nonempty.or(profile.shiftRight(k));
    }
    final Z free = mUnits.xor(nonempty.and(mUnits));
    Z starts = free;
    for (int k = 1; k < mBar && !starts.isZero(); ++k) {
      starts = starts.and(free.shiftRight(k * mBits));
    }
    // At a free row start a horizontal bar, unless that row is
    // covered by one of the chosen disjoint vertical bars.
    final Z next = profile.add(free.multiply(mBar)).subtract(mUnits);
    placements(starts, next, emit);
  }

  @Override
  public Z next() {
    return mBar == 1 ? Z.ONE : super.next();
  }
}
