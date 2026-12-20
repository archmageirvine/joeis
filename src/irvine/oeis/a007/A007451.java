package irvine.oeis.a007;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A007451 Denominators of expansion of exp x / sin x.
 * @author Sean A. Irvine
 */
public class A007451 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A007451() {
    super(0, new A007418().s());
  }
}
