package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009549 Expansion of e.g.f. sin(x)*sin(tanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009549 extends EgfSequence {

  /** Construct the sequence. */
  public A009549() {
    super(0, 2, "sin(x)*sin(tanh(x))");
  }
}
