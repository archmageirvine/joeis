package irvine.oeis.a121;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A121591 Expansion of (eta(q^5) / eta(q))^6 in powers of q.
 * @author Sean A. Irvine
 */
public class A121591 extends EulerTransform {

  /** Construct the sequence. */
  public A121591() {
    super(1, new PeriodicSequence(6, 6, 6, 6, 0), 1);
  }
}
