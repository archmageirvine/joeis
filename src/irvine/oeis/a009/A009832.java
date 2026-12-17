package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009832 Expansion of e.g.f. tanh(x)*exp(x).
 * @author Sean A. Irvine
 */
public class A009832 extends EgfSequence {

  /** Construct the sequence. */
  public A009832() {
    super(0, "exp(x)*tanh(x)");
  }
}
