package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A087814 Sequence gives A087655(n) for those n such that A087655(n) = A087655(n+1).
 * @author Sean A. Irvine
 */
public class A087814 extends Sequence1 {

  private final Sequence mS = new A087655();
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = mS.next();
      if (t.equals(mA)) {
        return t;
      }
    }
  }
}
