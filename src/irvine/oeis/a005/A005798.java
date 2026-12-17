package irvine.oeis.a005;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A005798 Expansion of (theta_2(q)/theta_3(q))^4/16 in powers of q.
 * @author Sean A. Irvine
 */
public class A005798 extends EtaProductSequence {

  /** Construct the sequence. */
  public A005798() {
    super(0, "[1,8;2,-24;4,16]", "0/1");
  }
}
