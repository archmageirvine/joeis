package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A088049 Beginning with 1 palindromes with prime successive differences.
 * @author Sean A. Irvine
 */
public class A088049 extends Sequence1 {

  private final Sequence mPalindromes = new A002113().skip();
  private Z mA = Z.NEG_ONE;

  @Override
  public Z next() {
    final Z t = mA;
    while (true) {
      mA = mPalindromes.next();
      if (mA.subtract(t).isProbablePrime()) {
        return mA;
      }
    }
  }
}
