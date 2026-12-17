package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032273 Shifts left 2 places under "DIJ" (bracelet, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032273 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032273() {
    super(Type.DIJ, 2, 1);
  }
}
