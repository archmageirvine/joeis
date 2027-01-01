package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000931;

/**
 * A130450 Sum of all n-digit Padovan numbers.
 * @author Gregory Morse
 */
public class A130450 extends Sequence1 {

  private final Sequence mSeq;
  private Z mNext;
  private Z mLimit = Z.ONE;

  protected A130450(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A130450() {
    this(new A000931());
  }

  @Override
  public Z next() {
    if (mNext == null) {
      mNext = mSeq.next();
    }
    mLimit = mLimit.multiply(10);
    Z sum = Z.ZERO;
    while (mNext.compareTo(mLimit) < 0) {
      sum = sum.add(mNext);
      mNext = mSeq.next();
    }
    return sum;
  }
}
