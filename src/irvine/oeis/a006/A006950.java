package irvine.oeis.a006;

import irvine.oeis.recur.PeriodicSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A006950 G.f.: Product_{k&gt;=1} (1 + x^(2*k - 1)) / (1 - x^(2*k)).
 * @author Sean A. Irvine
 */
public class A006950 extends EulerTransform {

  /** Construct the sequence. */
  public A006950() {
    // Cancel the factors 1 - x^(4k+2) after expanding each 1 + x^(2k+1).
    super(0, new PeriodicSequence(1, 0, 1, 1), 1);
  }
}
