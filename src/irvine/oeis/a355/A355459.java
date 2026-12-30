package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a332.A332383;
import irvine.oeis.a332.A332384;

/**
 * A355459 Real part of the Heighway/harter dragon curve points which are on the real axis.
 * @author Gregory Morse
 */
public class A355459 extends Sequence0 {

  private final Sequence mX = new A332383();
  private final Sequence mY = new A332384();
  private final boolean mImaginary;

  /**
   * Select the axis.
   * @param imaginary use the imaginary axis
   */
  protected A355459(final boolean imaginary) {
    mImaginary = imaginary;
  }

  /** Construct the sequence. */
  public A355459() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      final Z x = mX.next();
      final Z y = mY.next();
      if ((mImaginary ? x : y).isZero()) {
        return mImaginary ? y : x;
      }
    }
  }
}
