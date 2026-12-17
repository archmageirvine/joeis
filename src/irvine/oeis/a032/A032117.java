package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032117 Shifts left under "BIJ" (reversible, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032117 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032117() {
    super(Type.BIJ, 1, 2);
  }
}
