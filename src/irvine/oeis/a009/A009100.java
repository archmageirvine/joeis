package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009100 Expansion of e.g.f. cos(x)*cos(tanh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009100 extends EgfSequence {

  /** Construct the sequence. */
  public A009100() {
    super(0, 2, "cos(x)*cos(tanh(x))");
  }
}
