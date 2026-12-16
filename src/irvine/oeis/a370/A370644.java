package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a368.A368532;

/**
 * A370644 Number of minimal subsets of {2..n} such that it is not possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370644 extends Sequence0 {

  private final Sequence mObstructions = new FilterSequence(new A368532(), Z::isEven);
  private Z mNext = mObstructions.next();
  private Z mCount = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    while (mNext.bitLength() <= mN) {
      mCount = mCount.add(1);
      mNext = mObstructions.next();
    }
    return mCount;
  }
}
