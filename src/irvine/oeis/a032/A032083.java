package irvine.oeis.a032;

import irvine.oeis.transform.LabeledTransformFixedPoint;

/**
 * A032083 Shifts left 2 places under "BHJ" (reversible, identity, labeled) transform.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A032083 extends LabeledTransformFixedPoint {

  /** Construct the sequence. */
  public A032083() {
    super(2, 1, true);
  }
}
