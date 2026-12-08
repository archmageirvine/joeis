package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a247.A247665;

/**
 * A248389 Terms in A247665 that are less than the previous term.
 * @author Gregory Morse
 */
public class A248389 extends AbstractSequence {

  /** Construct the sequence. */
  public A248389() {
    super(1);
  }

  private final Sequence mA = new A247665();
  private Z mPrevious = mA.next();
  @Override
  public Z next() {
    while (true) {
      final Z previous = mPrevious;
      mPrevious = mA.next();
      if (mPrevious.compareTo(previous) < 0) {
        return mPrevious;
      }
    }
  }
}
