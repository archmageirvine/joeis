package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A220335 A modified Engel expansion for sqrt(3) - 1.
 * @author Gregory Morse
 */
public class A220335 extends Sequence1 {

  private Z mTrace;
  private int mIndex = 0;

  /** Construct the sequence. */
  public A220335() {
    this(4);
  }

  /**
   * Construct the sequence.
   * @param trace initial sum of the two reciprocal quadratic units
   */
  protected A220335(final long trace) {
    mTrace = Z.valueOf(trace);
  }

  @Override
  public Z next() {
    if (mIndex == 0) {
      ++mIndex;
      return Z.TWO;
    }
    if (mIndex == 1) {
      ++mIndex;
      return mTrace.divide2().add(1);
    }
    mIndex = 0;
    final Z t = mTrace;
    mTrace = t.square().subtract(2);
    return t;
  }
}
