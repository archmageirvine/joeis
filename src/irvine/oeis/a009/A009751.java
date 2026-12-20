package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009751 Expansion of e.g.f. tan(x)*tan(tanh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009751 extends EgfSequence {

  /** Construct the sequence. */
  public A009751() {
    super(0, 2, "tan(x)*tan(tanh(x))");
  }
}
