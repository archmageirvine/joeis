package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032082 Shifts left under "BHJ" (reversible, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032082 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032082() {
    super(1, 2, true);
  }
}
