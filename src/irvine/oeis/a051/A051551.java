package irvine.oeis.a051;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A051551 Denominators in expansion of 1/(10+sqrt(36+x)).
 * @author Sean A. Irvine
 */
public class A051551 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A051551() {
    super(0, new A051550().s());
  }
}
