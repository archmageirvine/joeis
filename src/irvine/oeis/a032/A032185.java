package irvine.oeis.a032;

import irvine.oeis.transform.IndistinctLabeledTransform;

/**
 * A032185 Shifts left under "CIJ" (necklace, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032185 extends IndistinctLabeledTransform {

  /** Construct the sequence. */
  public A032185() {
    super(Type.CIJ, 1, 2);
  }
}
