package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005374;

/**
 * A202342 Numbers occurring exactly twice in Hofstadter H-sequence A005374.
 * @author Sean A. Irvine
 */
public class A202342 extends Sequence1 {

  private final A005374 mSource = new A005374();

  private Z mA = Z.NEG_ONE;

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = mSource.next();
      if (t.equals(mA)) {
        return t;
      }
    }
  }
}
