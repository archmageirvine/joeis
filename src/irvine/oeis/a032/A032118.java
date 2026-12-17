package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032118 Shifts left 2 places under "BIJ" (reversible, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032118 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032118() {
    super(Type.BIJ, 2, 1);
  }
}
