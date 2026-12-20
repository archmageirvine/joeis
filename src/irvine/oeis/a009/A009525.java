package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009525 Expansion of sin(tanh(x))*x.
 * @author Sean A. Irvine
 */
public class A009525 extends EgfSequence {

  /** Construct the sequence. */
  public A009525() {
    super(0, 2, "sin(tanh(x))*x");
  }
}
