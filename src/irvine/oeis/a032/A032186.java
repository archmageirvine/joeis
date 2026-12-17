package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032186 Shifts left 2 places under "CIJ" (necklace, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032186 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032186() {
    super(Type.CIJ, 2, 1);
  }
}
