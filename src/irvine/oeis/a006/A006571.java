package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A006571 Expansion of q*Product_{k&gt;=1} (1-q^k)^2*(1-q^(11*k))^2.
 * @author Sean A. Irvine
 */
public class A006571 extends Sequence1 {

  private final EtaProductSequence mEta = new EtaProductSequence(1, "[1,2;11,2]");

  @Override
  public Z next() {
    return mEta.next();
  }
}
