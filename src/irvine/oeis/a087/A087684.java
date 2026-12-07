package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a006.A006158;

/**
 * A087684 Consecutive repeating elements in sequence A006158.
 * @author Sean A. Irvine
 */
public class A087684 extends A006158 {

  private Z mA = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = super.next();
      if (t.equals(mA)) {
        do {
          mA = super.next();
        } while (mA.equals(t));
        return t;
      }
    }
  }
}
