package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A217030 Semiprimes p such that next semiprime after p is p + 10.
 * @author Gregory Morse
 */
public class A217030 extends Sequence1 {

  private final A001358 mSeq = new A001358();
  private final int mGap;
  private Z mLast;

  protected A217030(final int gap) {
    mGap = gap;
  }

  /** Construct the sequence. */
  public A217030() {
    this(10);
  }

  @Override
  public Z next() {
    if (mLast == null) {
      mLast = mSeq.next();
    }
    while (true) {
      final Z prev = mLast;
      mLast = mSeq.next();
      if (mLast.equals(prev.add(mGap))) {
        return prev;
      }
    }
  }
}
