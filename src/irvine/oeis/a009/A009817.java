package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009817 Expansion of e.g.f. tanh(tan(x)*x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009817 extends EgfSequence {

  /** Construct the sequence. */
  public A009817() {
    super(0, 2, "tanh(tan(x)*x)");
  }
}
