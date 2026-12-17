package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032333 Shifts left under "CHJ" (necklace, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032333 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032333() {
    super(1, 1, false);
  }
}
