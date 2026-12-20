package irvine.oeis.a007;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A007332 Expansion of 6-dimensional cusp form (eta(q) * eta(q^3))^6 in powers of q.
 * @author Sean A. Irvine
 */
public class A007332 extends EulerTransform {

  /** Construct the sequence. */
  public A007332() {
    super(0, new PeriodicSequence(-6, -6, -12), 0, 1);
  }
}
