package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009090 Expansion of e.g.f. cos(tanh(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009090 extends EgfSequence {

  /** Construct the sequence. */
  public A009090() {
    super(0, "cos(tanh(x))/exp(x)");
  }
}
