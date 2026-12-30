package irvine.oeis.a332;

import java.util.function.IntSupplier;

import irvine.oeis.LatticeCurveSequence;
import irvine.oeis.a003.A003849;

/**
 * A332298 a(n) is the X-coordinate of the n-th point of the Fibonacci word fractal. Sequence A332299 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A332298 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A332298(final boolean y) {
    super(y, false, new IntSupplier() {
      private final A003849 mWord = new A003849();
      private int mTurn = -1;
      private int mHeading = 1;

      @Override
      public int getAsInt() {
        if (mWord.next().isZero()) {
          mHeading = Math.floorMod(mHeading + mTurn, 4);
        }
        mTurn = -mTurn;
        return mHeading;
      }
    });
  }

  /** Construct the sequence. */
  public A332298() {
    this(false);
  }
}
