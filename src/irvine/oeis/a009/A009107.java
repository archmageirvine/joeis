package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009107 Expansion of e.g.f. cos(x)/cos(tanh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009107 extends EgfSequence {

  /** Construct the sequence. */
  public A009107() {
    super(0, 2, "cos(x)/cos(tanh(x))");
  }
}
