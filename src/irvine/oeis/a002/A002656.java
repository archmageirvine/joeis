package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A002656 Expansion of (eta(q) * eta(q^7))^3 in powers of q.
 * @author Sean A. Irvine
 */
public class A002656 extends Sequence1 {

  private final EtaProductSequence mEta = new EtaProductSequence(1, "[1,3;7,3]");

  @Override
  public Z next() {
    return mEta.next();
  }
}
