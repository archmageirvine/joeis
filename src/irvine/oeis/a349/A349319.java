package irvine.oeis.a349;

import java.util.function.IntSupplier;

import irvine.oeis.LatticeCurveSequence;
import irvine.oeis.a062.A062756;

/**
 * A349319 a(n) is the X-coordinate of the n-th point of the hexdragon curve; sequence A349320 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A349319 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A349319(final boolean y) {
    super(y, true, new IntSupplier() {
      private final A062756 mTurns = new A062756();
      private boolean mHalf;
      private int mHeading;
      private int mNext;
      private long mN;

      @Override
      public int getAsInt() {
        // Split each terdragon turn into two equal turns.
        mHalf = !mHalf;
        if (mHalf) {
          mHeading = mNext;
          mNext = 2 * mTurns.a(++mN).intValue();
          return mHeading;
        }
        return mHeading + Integer.signum(mNext - mHeading);
      }
    });
  }

  /** Construct the sequence. */
  public A349319() {
    this(false);
  }
}
