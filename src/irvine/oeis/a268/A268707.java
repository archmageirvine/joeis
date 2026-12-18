package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A268707 Smallest n-digit prime having at least n-1 digits equal to 9.
 * @author Georg Fischer
 */
public class A268707 extends Sequence1 {

  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    mPower = mPower.multiply(10);
    final Z nines = mPower.subtract(1);
    for (Z place = mPower.divide(10); !place.isZero(); place = place.divide(10)) {
      for (int d = place.multiply(10).equals(mPower) ? 1 : 0; d < 9; ++d) {
        final Z t = nines.subtract(place.multiply(9 - d));
        if (t.isProbablePrime()) {
          return t;
        }
      }
    }
    return Z.NEG_ONE;
  }
}
