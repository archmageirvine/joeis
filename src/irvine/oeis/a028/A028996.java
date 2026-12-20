package irvine.oeis.a028;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A028996 Theta series of quadratic form with Gram matrix [ 4, 1, 0, 2; 1, 4, 2, 0; 0, 2, 4, -1; 2, 0, -1, 4 ].
 * @author Sean A. Irvine
 */
public class A028996 extends Sequence0 {

  // After Michael Somos
  private final EtaProductSequence mA = new EtaProductSequence(0, "[1,4;2,-2;11,4;22,-2]");
  private final EtaProductSequence mB = new EtaProductSequence(0, "[1,2;11,2]");
  private final EtaProductSequence mC = new EtaProductSequence(0, "[2,2;22,2]");
  private final EtaProductSequence mD = new EtaProductSequence(0, "[1,-2;2,4;11,-2;22,4]");
  private long mN = -1;

  private Z advance() {
    Z t = mA.next();
    if (++mN >= 1) {
      t = t.add(mB.next().multiply(4));
    }
    if (mN >= 2) {
      t = t.add(mC.next().multiply(4));
    }
    return mN >= 3 ? t.add(mD.next().multiply(4)) : t;
  }

  @Override
  public Z next() {
    if (mN >= 0) {
      advance();
    }
    return advance();
  }
}
