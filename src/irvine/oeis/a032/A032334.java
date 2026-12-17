package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032334 Shifts left under "CHJ" (necklace, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032334 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032334() {
    super(1, 2, false);
  }
}
