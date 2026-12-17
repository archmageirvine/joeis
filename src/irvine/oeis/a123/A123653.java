package irvine.oeis.a123;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A123653 Expansion of (eta(q^2)eta(q^6)/(eta(q)eta(q^3)))^6 in powers of q.
 * @author Sean A. Irvine
 */
public class A123653 extends EtaProductSequence {

  /** Construct the sequence. */
  public A123653() {
    super(1, "[1,-6;2,6;3,-6;6,6]");
  }
}
