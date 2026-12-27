package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a261.A261233;

/**
 * A276622 Simple self-inverse permutation of natural numbers: after a(0)=0, list each block of A261234(n) numbers in reverse order, from A261232(n) to A261233(1+n).
 * @author Gregory Morse
 */
public class A276622 extends Sequence0 {

  private final A261233 mEnds = new A261233();
  private Z mEnd = Z.NEG_ONE;
  private Z mLower = Z.ZERO;
  private Z mValue = Z.NEG_ONE;

  @Override
  public Z next() {
    if (mValue.compareTo(mLower) < 0) {
      mLower = mEnd.add(1);
      mEnd = mEnds.next();
      mValue = mEnd;
    }
    final Z result = mValue;
    mValue = mValue.subtract(1);
    return result;
  }
}
