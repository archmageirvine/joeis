package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A087815 Terms in A087816 that occur in a run of length more than 1.
 * @author Sean A. Irvine
 */
public class A087815 extends Sequence1 {

  private final Sequence mS = new A087816();
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z t = mA;
      mA = mS.next();
      if (t.equals(mA)) {
        do {
          mA = mS.next();
        } while (mA.equals(t));
        return t;
      }
    }
  }
}
