package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003586;

/**
 * A392739 3-smooth numbers k = s(i) such that s(i)/s(i+1) sets a record high, where s = A003586.
 * @author Gregory Morse
 */
public class A392739 extends Sequence1 {

  private final Sequence mSeq;
  private Z mLast;
  private Z mNum = Z.ZERO;
  private Z mDen = Z.ONE;

  protected A392739(final Sequence seq) {
    mSeq = seq;
    mLast = seq.next();
  }

  /** Construct the sequence. */
  public A392739() {
    this(new A003586());
  }

  @Override
  public Z next() {
    while (true) {
      final Z prev = mLast;
      mLast = mSeq.next();
      if (prev.multiply(mDen).compareTo(mLast.multiply(mNum)) > 0) {
        mNum = prev;
        mDen = mLast;
        return prev;
      }
    }
  }
}
