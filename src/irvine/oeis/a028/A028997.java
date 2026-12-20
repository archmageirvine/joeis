package irvine.oeis.a028;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A028997 Theta series of quadratic form with Gram matrix [ 4, 1, 0, 1; 1, 4, 1, 0; 0, 1, 4, -1; 1, 0, -1, 4 ].
 * @author Sean A. Irvine
 */
public class A028997 extends Sequence0 {

  // After Michael Somos
  private final EtaProductSequence mA = new EtaProductSequence(0, "[1,4;2,-2;7,4;14,-2]");
  private final EtaProductSequence mB = new EtaProductSequence(0, "[1,1;2,1;7,1;14,1]");
  private final EtaProductSequence mD = new EtaProductSequence(0, "[1,-2;2,4;7,-2;14,4]");
  private long mN = -1;

  @Override
  public Z next() {
    final Z a = mA.next();
    final Z t = ++mN == 0 ? a : a.add(mB.next().multiply(4));
    return mN < 2 ? t : t.add(mD.next().multiply(8));
  }
}
