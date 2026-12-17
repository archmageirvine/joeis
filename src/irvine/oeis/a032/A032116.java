package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032116 Shifts left under "BIJ" (reversible, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032116 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032116() {
    super(Type.BIJ, 1, 1);
  }
}
