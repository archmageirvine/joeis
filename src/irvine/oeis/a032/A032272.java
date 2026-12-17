package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032272 Shifts left under "DIJ" (bracelet, indistinct, labeled) transform, with a(1)=2.
 * @author Sean A. Irvine
 */
public class A032272 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032272() {
    super(Type.DIJ, 1, 2);
  }
}
