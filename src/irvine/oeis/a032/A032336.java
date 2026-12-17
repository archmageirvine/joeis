package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032336 Doubles (index 2+) under "CHJ" (necklace, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032336 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032336() {
    super(0, 2, false);
  }
}
