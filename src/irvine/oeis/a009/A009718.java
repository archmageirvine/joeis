package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009718 Expansion of tan(tanh(x))*x.
 * @author Sean A. Irvine
 */
public class A009718 extends EgfSequence {

  /** Construct the sequence. */
  public A009718() {
    super(0, 2, "tan(tanh(x))*x");
  }
}
