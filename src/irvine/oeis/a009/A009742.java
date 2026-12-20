package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009742 Expansion of tan(x)*sin(tan(x)).
 * @author Sean A. Irvine
 */
public class A009742 extends EgfSequence {

  /** Construct the sequence. */
  public A009742() {
    super(0, 2, "tan(x)*sin(tan(x))");
  }
}
