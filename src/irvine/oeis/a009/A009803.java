package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009803 Expansion of tanh(sinh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009803 extends EgfSequence {

  /** Construct the sequence. */
  public A009803() {
    super(0, "tanh(sinh(x))*exp(x)");
  }
}
