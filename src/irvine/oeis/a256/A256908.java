package irvine.oeis.a256;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256908 Initialization a(n)=0 for all n; if a(n)=0, a(n+kp)=n where p=prime(n) and k=0,1,2,...
 * @author Gregory Morse
 */
public class A256908 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int[] mValues = {};
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN >= mValues.length) {
      mValues = new int[2 * mN];
      long p = 1;
      for (int i = 1; i < mValues.length; ++i) {
        p = mPrime.nextPrime(p);
        for (long j = i; j < mValues.length; j += p) {
          if (mValues[(int) j] == 0) {
            mValues[(int) j] = i;
          }
        }
      }
    }
    return Z.valueOf(mValues[mN]);
  }
}
