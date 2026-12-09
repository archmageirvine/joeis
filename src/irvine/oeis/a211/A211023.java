package irvine.oeis.a211;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A211023 Value on the axis "y" of the endpoint of the structure of A211000 if the index is prime.
 * @author Gregory Morse
 */
public class A211023 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Sequence mWalk = new A211011().skip(1);
  private long mPrevious = 0;

  @Override
  public Z next() {
    final long p = mPrime.nextPrime(mPrevious);
    final Z result = mWalk.skip(p - mPrevious - 1).next();
    mPrevious = p;
    return result;
  }
}
