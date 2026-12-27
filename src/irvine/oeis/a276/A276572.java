package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a260.A260733;

/**
 * A276572 Simple self-inverse permutation of natural numbers: after a(0)=0, list each block of A260734(n) numbers in reverse order, from A260732(n) to A260733(1+n).
 * @author Gregory Morse
 */
public class A276572 extends Sequence0 {

  private final A260733 mEnds = new A260733();
  private Z mEnd = mEnds.next();
  private Z mValue = Z.ZERO;
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.compareTo(mEnd) > 0) {
      mEnd = mEnds.next();
      mValue = mEnd;
    }
    final Z result = mValue;
    mValue = mValue.subtract(1);
    return result;
  }
}
