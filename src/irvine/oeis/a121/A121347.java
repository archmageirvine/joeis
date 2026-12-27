package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A121347 Largest number whose factorial is less than (n!)^2.
 * @author Gregory Morse
 */
public class A121347 extends Sequence2 {

  private long mN = 1;
  private long mK = 1;
  private Z mLimit = Z.ONE;
  private Z mFact = Z.ONE;

  @Override
  public Z next() {
    mLimit = mLimit.multiply(++mN).multiply(mN);
    while (true) {
      final Z t = mFact.multiply(mK + 1);
      if (t.compareTo(mLimit) >= 0) {
        return Z.valueOf(mK);
      }
      ++mK;
      mFact = t;
    }
  }
}
