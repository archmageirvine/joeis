package irvine.oeis.a305;

import irvine.math.z.Z;

/**
 * A305672 Indices i where a run of nonzero values starts in A305671.
 * @author Gregory Morse
 */
public class A305672 extends A305671 {

  private final boolean mZero;
  private boolean mWasZero = true;
  private long mIndex = 0;
  private Z mValue = Z.ZERO;

  /**
   * Select the starts of zero or nonzero runs.
   * @param zero whether to select zero runs
   */
  protected A305672(final boolean zero) {
    mZero = zero;
  }

  /** Construct the sequence. */
  public A305672() {
    this(false);
  }

  /**
   * Value at the start of the selected run.
   * @return run value
   */
  protected Z value() {
    return mValue;
  }

  @Override
  public Z next() {
    while (true) {
      ++mIndex;
      mValue = super.next();
      if (mValue.isZero() != mWasZero) {
        mWasZero = !mWasZero;
        if (mWasZero == mZero) {
          return Z.valueOf(mIndex);
        }
      }
    }
  }
}
