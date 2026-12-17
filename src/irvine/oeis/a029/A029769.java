package irvine.oeis.a029;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A029769 Expansion of eta(q^2)^12 / theta_3(q)^3 in powers of q.
 * @author Sean A. Irvine
 */
public class A029769 extends EtaProductSequence {

  /** Construct the sequence. */
  public A029769() {
    super(1, "[1,6;2,-3;4,6]");
  }
}
