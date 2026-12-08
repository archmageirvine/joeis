package irvine.oeis.a251;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A251537 Odd numbers n such that A098548(n+2) &gt; A098548(n) + 6.
 * @author Gregory Morse
 */
public class A251537 extends Sequence1 {

  private final A251535 mOddTerms = new A251535();
  private Z mPrevious = mOddTerms.next();
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      mN += 2;
      final Z t = mOddTerms.next();
      final boolean accept = t.subtract(mPrevious).compareTo(Z.SIX) > 0;
      mPrevious = t;
      if (accept) {
        return Z.valueOf(mN);
      }
    }
  }
}
