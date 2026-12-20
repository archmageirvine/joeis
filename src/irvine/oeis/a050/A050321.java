package irvine.oeis.a050;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004396;

/**
 * A050321 k such that A050292(k) is different from A004396(k).
 * @author Sean A. Irvine
 */
public class A050321 extends Sequence0 {

  private final A050292 mSource = new A050292();

  private final A004396 mA = new A004396();
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    while (true) {
      final Z a = mA.next();
      final Z b = mSource.next();
      mN = mN.add(1);
      if (!a.equals(b)) {
        return mN;
      }
    }
  }
}
