package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Fixed points of an iterated Euler transform followed by a shift.
 * @author Gregory Morse
 */
public class IteratedEulerShift extends Sequence0 {

  private final Sequence mTransform;
  private Z mLast = Z.ONE;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param repeats number of Euler transforms
   */
  public IteratedEulerShift(final int repeats) {
    Sequence source = new LambdaSequence(1, n -> mLast);
    for (int k = 0; k < repeats; ++k) {
      source = new EulerTransform(source);
    }
    mTransform = source;
  }

  @Override
  public Z next() {
    switch (++mN) {
      case 0:
        return Z.ZERO;
      case 1:
        return Z.ONE;
      default:
        mLast = mTransform.next();
        return mLast;
    }
  }
}
