package irvine.oeis.a138;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138528 a(1) = 1. The n-th run (after the initial 1) of A138529(n) terms is (1,2,3,...,A138529(n)), where A138529(n) = Sum_{k=1..n} a(k).
 * @author Gregory Morse
 */
public class A138528 extends Sequence1 {

  private final ArrayDeque<Z> mSums = new ArrayDeque<>();
  private Z mSum = Z.ZERO;
  private Z mLimit = Z.ONE;
  private Z mK = Z.ZERO;

  @Override
  public Z next() {
    if (mK.equals(mLimit)) {
      mLimit = mSums.remove();
      mK = Z.ZERO;
    }
    mK = mK.add(1);
    mSum = mSum.add(mK);
    mSums.add(mSum);
    return mK;
  }
}
