package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032335 Shifts left 2 places under "CHJ" (necklace, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032335 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032335() {
    super(2, 1, false);
  }
}
