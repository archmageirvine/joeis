package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A181176 The minimum absolute value obtainable by partitioning the first n consecutive integers into two sets 1,2,...,k and k+1,k+2,...,n, and subtracting the two sums of the sets.
 * @author Gregory Morse
 */
public class A181176 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mSum = Z.ZERO;
  private Z mK = Z.ZERO;
  private Z mDoublePrefix = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    mSum = mSum.add(mN);
    while (mDoublePrefix.compareTo(mSum) < 0) {
      mK = mK.add(1);
      mDoublePrefix = mDoublePrefix.add(mK.multiply2());
    }
    final Z excess = mDoublePrefix.subtract(mSum);
    return excess.min(mK.multiply2().subtract(excess));
  }
}
