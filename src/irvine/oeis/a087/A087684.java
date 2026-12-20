package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006158;

/**
 * A087684 Consecutive repeating elements in sequence A006158.
 * @author Sean A. Irvine
 */
public class A087684 extends Sequence1 {

  private final A006158 mSource = new A006158();

  private Z mA = mSource.next();

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = mSource.next();
      if (t.equals(mA)) {
        do {
          mA = mSource.next();
        } while (mA.equals(t));
        return t;
      }
    }
  }
}
