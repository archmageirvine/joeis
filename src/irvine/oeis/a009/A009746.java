package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009746 Expansion of e.g.f. tan(x)*sinh(tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009746 extends EgfSequence {

  /** Construct the sequence. */
  public A009746() {
    super(0, 2, "tan(x)*sinh(tan(x))");
  }
}
