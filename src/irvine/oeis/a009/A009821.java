package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009821 Expansion of tanh(tanh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009821 extends EgfSequence {

  /** Construct the sequence. */
  public A009821() {
    super(0, "tanh(tanh(x))*exp(x)");
  }
}
