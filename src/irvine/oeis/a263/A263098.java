package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002182;

/**
 * A263098 a(n) = Max( tau(k) : k=1,2,3,...,n^2 ) where tau(k) = A000005(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A263098 extends Sequence1 {

  private final A002182 mRecords = new A002182();
  private Z mNext = mRecords.next();
  private Z mMax = Z.ZERO;
  private long mN;

  @Override
  public Z next() {
    final Z square = Z.valueOf(++mN).square();
    while (mNext.compareTo(square) <= 0) {
      mMax = Functions.SIGMA0.z(mNext);
      mNext = mRecords.next();
    }
    return mMax;
  }
}
