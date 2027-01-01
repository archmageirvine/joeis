package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A264046 Numbers k such that k and k+6 are consecutive semiprimes.
 * @author Gregory Morse
 */
public class A264046 extends Sequence1 {

  private final Sequence mSeq;
  private final int mGap;
  private Z mPrevious;

  protected A264046(final Sequence seq, final int gap) {
    mSeq = seq;
    mGap = gap;
  }

  /** Construct the sequence. */
  public A264046() {
    this(new A001358(), 6);
  }

  @Override
  public Z next() {
    while (true) {
      final Z prev = mPrevious;
      mPrevious = mSeq.next();
      if (prev != null && mPrevious.subtract(prev).equals(Z.valueOf(mGap))) {
        return prev;
      }
    }
  }
}
