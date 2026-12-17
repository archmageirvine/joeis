package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032084 Doubles (index 2+) under "BHJ" (reversible, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032084 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032084() {
    super(0, 2, true);
  }
}
