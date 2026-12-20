package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009705 E.g.f. tan(tan(x)*sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009705 extends EgfSequence {

  /** Construct the sequence. */
  public A009705() {
    super(0, 2, "tan(tan(x)*sin(x))");
  }
}
