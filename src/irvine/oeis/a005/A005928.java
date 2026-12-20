package irvine.oeis.a005;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A005928 G.f.: s(1)^3/s(3), where s(k) = eta(q^k) and eta(q) is Dedekind's function, cf. A010815.
 * @author Sean A. Irvine
 */
public class A005928 extends EulerTransform {

  /** Construct the sequence. */
  public A005928() {
    super(0, new PeriodicSequence(-3, -3, -2), 1);
  }
}
