package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a368.A368532;

/**
 * A370642 Number of minimal subsets of {1..n} such that it is not possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370642 extends Sequence0 {

  private final Sequence mObstructions = new A368532();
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
