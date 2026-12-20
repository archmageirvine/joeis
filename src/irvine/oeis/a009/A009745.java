package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009745 Expansion of e.g.f tan(x)*sinh(sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009745 extends EgfSequence {

  /** Construct the sequence. */
  public A009745() {
    super(0, 2, "tan(x)*sinh(sin(x))");
  }
}
