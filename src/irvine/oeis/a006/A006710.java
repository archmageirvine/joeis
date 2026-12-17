package irvine.oeis.a006;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A006710 Expansion of eta(q^10)^12/(eta(q^2)^4*eta(q^5)^8) in powers of q.
 * @author Sean A. Irvine
 */
public class A006710 extends EtaProductSequence {

  /** Construct the sequence. */
  public A006710() {
    super(3, "[2,-4;5,-8;10,12]");
  }
}
