package irvine.oeis.a121;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A121596 Expansion of q^(-1/2)(eta(q^3)/eta(q))^6 in powers of q.
 * @author Sean A. Irvine
 */
public class A121596 extends EtaProductSequence {

  /** Construct the sequence. */
  public A121596() {
    super(0, "[1,-6;3,6]");
  }
}
