package irvine.oeis.a092;

import irvine.math.z.Z;

/**
 * A092600 Largest natural number x=a[n] for which sum of decimal digits exceeds x/n; for n=1, the case when no such number exists, a[1]=0 was taken arbitrarily.
 * @author Gregory Morse
 */
public class A092600 extends A092599 {

  @Override
  public Z next() {
    super.next();
    return Z.valueOf(mLargest);
  }
}
