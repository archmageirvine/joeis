package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009743 Expansion of e.g.f. tan(x)*sin(tanh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009743 extends EgfSequence {

  /** Construct the sequence. */
  public A009743() {
    super(0, 2, "tan(x)*sin(tanh(x))");
  }
}
