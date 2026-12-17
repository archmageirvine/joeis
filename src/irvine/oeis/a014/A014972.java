package irvine.oeis.a014;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A014972 Expansion of (theta_3(q) / theta_4(q) )^4 in powers of q; also of 1 / (1 - lambda(z)).
 * @author Sean A. Irvine
 */
public class A014972 extends EtaProductSequence {

  /** Construct the sequence. */
  public A014972() {
    super(0, "[1,-16;2,24;4,-8]");
  }
}
