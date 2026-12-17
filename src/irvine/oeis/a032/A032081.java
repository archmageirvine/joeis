package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032081 Shifts left under "BHJ" (reversible, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032081 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032081() {
    super(1, 1, true);
  }
}
